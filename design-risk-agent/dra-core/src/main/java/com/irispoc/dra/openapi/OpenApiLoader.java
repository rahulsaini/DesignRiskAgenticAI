package com.irispoc.dra.openapi;
import com.irispoc.dra.model.ApiSpec;import java.nio.file.Path;
public class OpenApiLoader { public ApiSpec load(Path path){ return new ApiSpec(path.toString()); }}