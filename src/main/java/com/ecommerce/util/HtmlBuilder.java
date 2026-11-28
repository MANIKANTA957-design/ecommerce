package com.ecommerce.util;

import com.ecommerce.model.CartItem;
import com.ecommerce.model.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.List;

public class HtmlBuilder {

    private static final String CSS = ""
            + ":root { --ink:#24304f; --muted:#58647e; --brand:#3864db; --brand-dark:#2749b8; --green:#07877e; --danger:#c94c78; --line:rgba(99,111,157,.2); --surface:rgba(255,255,255,.68); --shadow:0 16px 42px rgba(54,58,112,.14); }"
            + "* { margin:0; padding:0; box-sizing:border-box; }"
            + "html { scroll-behavior:smooth; }"
            + "body { min-height:100vh; font-family:Inter,Segoe UI,Roboto,Helvetica,Arial,sans-serif; background-color:#f7eddf; background-image:url('data:image/svg+xml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHZpZXdCb3g9IjAgMCAxNjAwIDExMDAiIHByZXNlcnZlQXNwZWN0UmF0aW89InhNaWRZTWlkIHNsaWNlIj4NCiAgPGRlZnM+DQogICAgPGxpbmVhckdyYWRpZW50IGlkPSJjaGFtcGFnbmUiIHgxPSIwIiB5MT0iMCIgeDI9IjEiIHkyPSIxIj4NCiAgICAgIDxzdG9wIG9mZnNldD0iMCIgc3RvcC1jb2xvcj0iI2Y3ZWRkZiIvPg0KICAgICAgPHN0b3Agb2Zmc2V0PSIuNDgiIHN0b3AtY29sb3I9IiNmZmY4ZWQiLz4NCiAgICAgIDxzdG9wIG9mZnNldD0iMSIgc3RvcC1jb2xvcj0iI2Y0ZThkYyIvPg0KICAgIDwvbGluZWFyR3JhZGllbnQ+DQogICAgPHJhZGlhbEdyYWRpZW50IGlkPSJsYXZlbmRlciI+DQogICAgICA8c3RvcCBzdG9wLWNvbG9yPSIjZGVkOWY3IiBzdG9wLW9wYWNpdHk9Ii43NiIvPg0KICAgICAgPHN0b3Agb2Zmc2V0PSIxIiBzdG9wLWNvbG9yPSIjZGVkOWY3IiBzdG9wLW9wYWNpdHk9IjAiLz4NCiAgICA8L3JhZGlhbEdyYWRpZW50Pg0KICAgIDxyYWRpYWxHcmFkaWVudCBpZD0ibWludCI+DQogICAgICA8c3RvcCBzdG9wLWNvbG9yPSIjZDVlZWUwIiBzdG9wLW9wYWNpdHk9Ii43Ii8+DQogICAgICA8c3RvcCBvZmZzZXQ9IjEiIHN0b3AtY29sb3I9IiNkNWVlZTAiIHN0b3Atb3BhY2l0eT0iMCIvPg0KICAgIDwvcmFkaWFsR3JhZGllbnQ+DQogICAgPHJhZGlhbEdyYWRpZW50IGlkPSJwaW5rIj4NCiAgICAgIDxzdG9wIHN0b3AtY29sb3I9IiNmNGRjZTMiIHN0b3Atb3BhY2l0eT0iLjYyIi8+DQogICAgICA8c3RvcCBvZmZzZXQ9IjEiIHN0b3AtY29sb3I9IiNmNGRjZTMiIHN0b3Atb3BhY2l0eT0iMCIvPg0KICAgIDwvcmFkaWFsR3JhZGllbnQ+DQogICAgPHJhZGlhbEdyYWRpZW50IGlkPSJza3kiPg0KICAgICAgPHN0b3Agc3RvcC1jb2xvcj0iI2Q5ZWJmMiIgc3RvcC1vcGFjaXR5PSIuNjIiLz4NCiAgICAgIDxzdG9wIG9mZnNldD0iMSIgc3RvcC1jb2xvcj0iI2Q5ZWJmMiIgc3RvcC1vcGFjaXR5PSIwIi8+DQogICAgPC9yYWRpYWxHcmFkaWVudD4NCiAgPC9kZWZzPg0KICA8cmVjdCB3aWR0aD0iMTYwMCIgaGVpZ2h0PSIxMTAwIiBmaWxsPSJ1cmwoI2NoYW1wYWduZSkiLz4NCiAgPGVsbGlwc2UgY3g9IjE4MCIgY3k9IjE3MCIgcng9IjYwMCIgcnk9IjUyMCIgZmlsbD0idXJsKCNwaW5rKSIvPg0KICA8ZWxsaXBzZSBjeD0iMTQzMCIgY3k9IjIyMCIgcng9IjYyMCIgcnk9IjU4MCIgZmlsbD0idXJsKCNsYXZlbmRlcikiLz4NCiAgPGVsbGlwc2UgY3g9IjEwNTAiIGN5PSI5NzAiIHJ4PSI3MjAiIHJ5PSI1NDAiIGZpbGw9InVybCgjbWludCkiLz4NCiAgPGVsbGlwc2UgY3g9IjI1MCIgY3k9IjkyMCIgcng9IjU4MCIgcnk9IjUwMCIgZmlsbD0idXJsKCNza3kpIi8+DQo8L3N2Zz4NCg=='); background-size:cover; background-position:center; background-attachment:fixed; color:var(--ink); line-height:1.6; }"
            + "a { color:var(--brand); text-decoration:none; transition:color .2s ease,background .2s ease,transform .2s ease,border-color .2s ease,box-shadow .2s ease; }"
            + "a:hover { color:var(--brand-dark); }"
            + ".nav { position:sticky; top:0; z-index:50; min-height:72px; background:linear-gradient(105deg,rgba(42,76,176,.85),rgba(83,75,180,.83) 56%,rgba(38,142,155,.84)); backdrop-filter:blur(14px); color:#fff; padding:13px 32px; display:flex; align-items:center; justify-content:space-between; gap:18px; box-shadow:0 8px 28px rgba(42,58,130,.2); }"
            + ".nav a { color:#fff; }"
            + ".nav .brand { display:flex; align-items:center; gap:9px; font-size:22px; font-weight:850; letter-spacing:-.5px; text-shadow:0 2px 8px rgba(28,38,105,.24); white-space:nowrap; }"
            + ".nav .links { display:flex; align-items:center; justify-content:flex-end; gap:5px; flex-wrap:wrap; }"
            + ".nav .links>a { margin-left:2px; padding:8px 12px; border:1px solid transparent; border-radius:999px; font-size:14px; font-weight:650; }"
            + ".nav .links>a:hover { background:rgba(255,255,255,.18); border-color:rgba(255,255,255,.2); color:#fff; transform:translateY(-1px); }"
            + ".nav .links>span { margin:0 8px; color:#e4e9ff !important; font-size:13px; font-weight:700; }"
            + ".nav .links>a.cart-link { display:inline-flex; align-items:center; gap:6px; background:rgba(255,255,255,.15); border-color:rgba(255,255,255,.24); }"
            + ".cart-icon { font-size:17px; }"
            + ".cart-count { min-width:21px; height:21px; padding:1px 6px; display:inline-flex; align-items:center; justify-content:center; border-radius:999px; color:#fff; background:linear-gradient(135deg,#f178a4,#bf63c7); font-size:11px; font-weight:850; box-shadow:0 2px 8px rgba(41,32,104,.28); }"
            + ".container { max-width:1200px; min-height:calc(100vh - 174px); margin:34px auto; padding:0 24px; }"
            + ".grid { display:grid; grid-template-columns:repeat(auto-fill,minmax(240px,1fr)); gap:22px; }"
            + ".card { background:rgba(255,255,255,.66); backdrop-filter:blur(12px); border:1px solid rgba(255,255,255,.74); border-radius:20px; padding:18px; box-shadow:0 8px 25px rgba(53,61,122,.12); transition:transform .24s ease,box-shadow .24s ease,border-color .24s ease; }"
            + ".card:hover { transform:translateY(-6px); border-color:rgba(119,134,218,.48); box-shadow:0 18px 35px rgba(53,61,122,.2); }"
            + ".card img { width:100%; height:190px; object-fit:cover; border-radius:14px; background:rgba(228,236,248,.72); }"
            + ".card h3 { margin:14px 0 6px; font-size:17px; line-height:1.35; letter-spacing:-.2px; }"
            + ".card h3 a { color:var(--ink); }"
            + ".card h3 a:hover { color:var(--brand); }"
            + ".card .price { color:#087c73; font-weight:850; font-size:21px; margin:7px 0 12px; }"
            + ".card .cat { display:inline-block; padding:5px 10px; border-radius:999px; background:linear-gradient(100deg,rgba(211,226,255,.9),rgba(236,218,250,.9)); color:#4c4a99; font-size:11px; font-weight:850; text-transform:uppercase; letter-spacing:.5px; }"
            + ".card>div:last-child { margin-top:10px; }"
            + "table { width:100%; border-collapse:separate; border-spacing:0; overflow:hidden; background:rgba(255,255,255,.68); backdrop-filter:blur(10px); border:1px solid rgba(255,255,255,.75); border-radius:16px; box-shadow:0 8px 25px rgba(53,61,122,.1); }"
            + "th,td { padding:13px 16px; text-align:left; border-bottom:1px solid var(--line); vertical-align:middle; }"
            + "th { background:rgba(224,232,255,.76); color:#39466d; font-size:12px; text-transform:uppercase; letter-spacing:.5px; }"
            + "tr:last-child td { border-bottom:none; }"
            + "tbody tr { transition:background .18s ease; }"
            + "tbody tr:hover { background:rgba(225,237,255,.54); }"
            + ".btn { display:inline-flex; align-items:center; justify-content:center; min-height:42px; padding:10px 18px; background:linear-gradient(115deg,#3977e8,#745bd3) !important; color:#fff !important; border:1px solid rgba(74,94,205,.36); border-radius:11px; cursor:pointer; font-family:inherit; font-size:14px; font-weight:750; line-height:1.2; box-shadow:0 7px 16px rgba(63,91,201,.24); transition:filter .18s ease,transform .18s ease,box-shadow .18s ease; }"
            + ".btn:hover { filter:saturate(1.13) brightness(1.04); color:#fff !important; text-decoration:none; transform:translateY(-2px); box-shadow:0 11px 22px rgba(63,91,201,.3); }"
            + ".btn:active { transform:translateY(0); }"
            + ".btn-danger { background:linear-gradient(115deg,#e56b89,#c65183) !important; border-color:#cf6483; box-shadow:0 6px 14px rgba(201,76,120,.2); }"
            + ".btn-green { background:linear-gradient(115deg,#08a795,#258eaa) !important; border-color:#168f96; box-shadow:0 7px 15px rgba(8,135,126,.2); }"
            + "form.inline { display:inline-flex; }"
            + ".form-group { margin-bottom:18px; }"
            + ".form-group label { display:block; margin-bottom:7px; color:#34405f; font-weight:750; font-size:13px; }"
            + ".form-group input, .form-group textarea, .form-group select { width:100%; padding:11px 13px; border:1px solid rgba(108,124,170,.28); border-radius:10px; background:rgba(255,255,255,.72); color:var(--ink); font-family:inherit; font-size:14px; outline:none; transition:border-color .18s ease,box-shadow .18s ease,background .18s ease; }"
            + ".form-group textarea { resize:vertical; min-height:92px; }"
            + ".form-group input:focus, .form-group textarea:focus, .form-group select:focus { border-color:#7c9bf2; box-shadow:0 0 0 4px rgba(83,106,217,.14); background:rgba(255,255,255,.9); }"
            + ".form-group input::placeholder, .form-group textarea::placeholder { color:#78839b; }"
            + ".form-box { max-width:460px; margin:48px auto; background:linear-gradient(145deg,rgba(255,255,255,.78),rgba(238,240,255,.65)); backdrop-filter:blur(14px); padding:34px; border-radius:22px; border:1px solid rgba(255,255,255,.82); box-shadow:var(--shadow); }"
            + ".form-box h2 { margin-bottom:22px; text-align:center; letter-spacing:-.5px; }"
            + ".msg { padding:13px 16px; border-radius:12px; margin-bottom:18px; border:1px solid transparent; font-weight:650; }"
            + ".msg-error { background:rgba(255,226,234,.9); border-color:#f0b9ca; color:#8e3154; }"
            + ".msg-success { background:rgba(217,245,233,.9); border-color:#a7dec6; color:#176653; }"
            + ".detail-layout { display:flex; align-items:flex-start; gap:36px; background:rgba(255,255,255,.66); backdrop-filter:blur(13px); padding:30px; border-radius:22px; border:1px solid rgba(255,255,255,.78); box-shadow:var(--shadow); }"
            + ".detail-layout img { width:min(42%,360px); height:360px; object-fit:cover; border-radius:16px; background:rgba(228,236,248,.72); }"
            + ".detail-info { flex:1; min-width:0; }"
            + ".detail-info h2 { margin-bottom:12px; font-size:28px; letter-spacing:-.7px; }"
            + ".detail-info .price { font-size:28px; color:#07877e; font-weight:850; margin:12px 0 14px; }"
            + ".detail-info p { color:var(--muted); margin:10px 0; }"
            + ".detail-info form { margin-top:18px; }"
            + ".search-bar { display:flex; align-items:center; gap:10px; margin-bottom:22px; background:rgba(255,255,255,.68); backdrop-filter:blur(10px); padding:10px; border:1px solid rgba(255,255,255,.78); border-radius:15px; box-shadow:0 6px 18px rgba(53,61,122,.1); }"
            + ".search-bar input { flex:1; min-width:120px; padding:11px 13px; border:0; border-radius:9px; background:transparent; color:var(--ink); font-family:inherit; font-size:14px; outline:none; }"
            + ".search-bar input:focus { background:rgba(224,232,255,.58); }"
            + ".hero { text-align:center; padding:58px 24px; background:linear-gradient(130deg,rgba(255,255,255,.69),rgba(226,234,255,.62) 55%,rgba(246,224,242,.6)); backdrop-filter:blur(13px); border-radius:26px; margin-bottom:32px; border:1px solid rgba(255,255,255,.82); box-shadow:var(--shadow); }"
            + ".hero h1 { margin-bottom:10px; font-size:42px; line-height:1.15; letter-spacing:-1.4px; color:#293a77; }"
            + ".hero p { max-width:620px; margin:0 auto 22px; color:#58647e; font-size:17px; }"
            + ".footer { text-align:center; padding:24px 16px 28px; color:#52617d; font-size:13px; border-top:1px solid rgba(255,255,255,.54); background:rgba(238,235,246,.48); backdrop-filter:blur(10px); }"
            + "@supports (-webkit-touch-callout:none) { body { background-attachment:scroll; } }"
            + "@media (max-width:760px) {"
            + ".nav { position:relative; align-items:flex-start; flex-direction:column; gap:10px; padding:13px 16px; }"
            + ".nav .links { width:100%; justify-content:flex-start; gap:2px; }"
            + ".nav .links>a { margin:0 2px 0 0; padding:7px 9px; font-size:13px; }"
            + ".nav .links>span { display:none; }"
            + "body { background-attachment:scroll; }"
            + ".container { margin:22px auto; padding:0 14px; min-height:calc(100vh - 190px); }"
            + ".hero { padding:42px 18px; border-radius:20px; }"
            + ".hero h1 { font-size:32px; }"
            + ".grid { grid-template-columns:repeat(auto-fill,minmax(180px,1fr)); gap:14px; }"
            + ".card { padding:14px; border-radius:16px; }"
            + ".card img { height:150px; }"
            + ".detail-layout { flex-direction:column; gap:20px; padding:18px; }"
            + ".detail-layout img { width:100%; height:auto; max-height:360px; }"
            + ".detail-info h2 { font-size:24px; }"
            + ".search-bar { flex-wrap:wrap; }"
            + ".search-bar input { flex-basis:100%; }"
            + ".form-box { margin:24px auto; padding:24px 18px; }"
            + "table { display:block; overflow-x:auto; white-space:nowrap; }"
            + "th,td { padding:11px 12px; }"
            + "}"
            + "@media (max-width:420px) {"
            + ".grid { grid-template-columns:1fr; }"
            + ".nav .links>a { font-size:12px; }"
            + ".hero h1 { font-size:27px; }"
            + ".card img { height:190px; }"
            + ".btn { width:100%; }"
            + ".card .btn, .card form.inline, .card form.inline .btn { width:auto; }"
            + "}";

    public static String pageStart(String title, HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        int cartCount = 0;
        if (session != null) {
            @SuppressWarnings("unchecked")
            List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
            if (cart != null) cartCount = cart.size();
        }

        String cp = request.getContextPath();

        StringBuilder sb = new StringBuilder();
        sb.append("<!DOCTYPE html><html><head>");
        sb.append("<meta charset='UTF-8'>");
        sb.append("<meta name='viewport' content='width=device-width,initial-scale=1'>");
        sb.append("<title>").append(title).append(" - ShopEasy</title>");
        sb.append("<style>").append(CSS).append("</style>");
        sb.append("</head><body>");

        // Navigation bar
        sb.append("<div class='nav'>");
        sb.append("<a href='").append(cp).append("/home' class='brand' style='margin-left:0;color:#fff;'>&#128722; ShopEasy</a>");
        sb.append("<div class='links'>");
        sb.append("<a href='").append(cp).append("/home'>Home</a>");
        sb.append("<a href='").append(cp).append("/products'>Products</a>");
        sb.append("<a href='").append(cp).append("/cart' class='cart-link'><span class='cart-icon' aria-hidden='true'>&#128722;</span><span>Cart</span><span class='cart-count'>").append(cartCount).append("</span></a>");

        if (user != null) {
            sb.append("<a href='").append(cp).append("/orders'>My Orders</a>");
            sb.append("<span style='color:#93c5fd;'>Hi, ").append(escapeHtml(user.getFullName())).append("</span>");
            sb.append("<a href='").append(cp).append("/logout'>Logout</a>");
        } else {
            sb.append("<a href='").append(cp).append("/login'>Login</a>");
            sb.append("<a href='").append(cp).append("/register'>Register</a>");
        }

        sb.append("</div></div>");
        sb.append("<div class='container'>");
        return sb.toString();
    }

    public static String pageEnd() {
        return "</div><div class='footer'>&copy; 2026 ShopEasy. All rights reserved.</div></body></html>";
    }

    public static String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }

    public static String message(String text, boolean isError) {
        String cls = isError ? "msg msg-error" : "msg msg-success";
        return "<div class='" + cls + "'>" + escapeHtml(text) + "</div>";
    }
}
