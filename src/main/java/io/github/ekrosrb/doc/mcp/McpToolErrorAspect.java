package io.github.ekrosrb.doc.mcp;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

/**
 * Names the failed tool in the error text returned to agents, for validation and service errors alike.
 */
@Aspect
@Component
public class McpToolErrorAspect {

  @AfterThrowing(pointcut = "@annotation(mcpTool)", throwing = "exception", argNames = "joinPoint,mcpTool,exception")
  public void addToolName(JoinPoint joinPoint, McpTool mcpTool, RuntimeException exception) {
    throw new IllegalStateException("Error invoking method: " + joinPoint.getSignature().getName(), exception);
  }
}
