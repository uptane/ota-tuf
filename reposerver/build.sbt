libraryDependencies ++=
  Seq("software.amazon.awssdk" % "s3" % "2.59.15", "software.amazon.awssdk" % "sts" % "2.60.0")

Compile / mainClass := Some("com.advancedtelematic.tuf.reposerver.Boot")

fork := true
