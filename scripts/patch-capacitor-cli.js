"use strict";

const fs = require("node:fs");
const path = require("node:path");

const templatePath = path.join(
  __dirname,
  "..",
  "node_modules",
  "@capacitor",
  "cli",
  "dist",
  "util",
  "template.js"
);
const source = fs.readFileSync(templatePath, "utf8");
const oldCall = "await tar_1.default.extract(";
const compatibleCall = "await tar_1.extract(";

if (source.includes(oldCall)) {
  fs.writeFileSync(templatePath, source.replace(oldCall, compatibleCall));
} else if (!source.includes(compatibleCall)) {
  throw new Error(`Unsupported Capacitor CLI template implementation: ${templatePath}`);
}
