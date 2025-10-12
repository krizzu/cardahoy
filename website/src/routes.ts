import { type RouteConfig, index, route } from "@react-router/dev/routes";

export default [
  index("routes/main/route.ts"),
  route("privacy-policy", "routes/privacy-policy/route.ts"),
] satisfies RouteConfig;
