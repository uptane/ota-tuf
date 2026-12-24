libraryDependencies ++=
  Seq("software.amazon.awssdk" % "s3" % "2.61.7", "software.amazon.awssdk" % "sts" % "2.61.5")

Compile / mainClass := Some("com.advancedtelematic.tuf.reposerver.Boot")

fork := true
