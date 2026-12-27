"use strict";

const fs = require("node:fs");
const path = require("node:path");

const root = path.join(__dirname, "..");
const packagePath = "pk/akhuwat/apnagharcalculator";
const activityPath = path.join(root, "android", "app", "src", "main", "java", packagePath, "MainActivity.java");
const pluginPath = path.join(root, "android", "app", "src", "main", "java", packagePath, "FileExportPlugin.java");
const sourcePluginPath = path.join(root, "native", "android", "FileExportPlugin.java");

let activity = fs.readFileSync(activityPath, "utf8");
if (!activity.includes("FileExportPlugin.class")) {
  activity = activity.replace(
    "public class MainActivity extends BridgeActivity {}",
    "public class MainActivity extends BridgeActivity {\n" +
      "    @Override\n" +
      "    protected void load() {\n" +
      "        registerPlugin(FileExportPlugin.class);\n" +
      "        super.load();\n" +
      "    }\n" +
      "}"
  );
  if (!activity.includes("FileExportPlugin.class")) {
    throw new Error(`Could not register the native export plugin in ${activityPath}`);
  }
  fs.writeFileSync(activityPath, activity);
}

fs.copyFileSync(sourcePluginPath, pluginPath);
