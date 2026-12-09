package com.payload.parser.controller;

import com.github.benmanes.caffeine.cache.Cache;
import com.payload.parser.model.ShareMeta;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;

@Controller
@RequestMapping
public class ViewHandler {

    @Autowired
    private Cache<String, ShareMeta> cache;

    @GetMapping("/")
    public String  viewHomePage(){
        return "home.html";
    }

    @GetMapping("/parser")
    public String  viewParserPage(){
    return "jsonxmlformater.html";
}

    @GetMapping("/learnings")
    public String  learnings(){
        return "learning.html";
    }

    @GetMapping("/blogs")
    public String  blogs(){
        return "blogs.html";
    }

    // Only known articles match; any other /blog/... URL falls through to the 404 page.
    // The files live in /articles/ so the forward doesn't match this mapping again.
    @GetMapping("/blog/{slug:what-is-json|open-json-in-excel|what-is-jwt|json-schema-validation|xml-to-json-conversion|large-json-files|what-is-xml|yaml-vs-json|cron-expression-guide|sql-formatting-best-practices}")
    public String article(@PathVariable String slug) {
        return "/articles/" + slug + ".html";
    }

    @GetMapping("/about")
    public String about() {
        return "about.html";
    }


    @GetMapping("/privacy")
    public String  privacy(){
        return "privacy.html";
    }

    @GetMapping("/terms")
    public String terms() {
        return "terms.html";
    }

    @GetMapping("/contact")
    public String  contact(){
        return "contact-us.html";
    }

    @GetMapping("/json-parser")
    public String  jsonParser(){
        return "jsoneditor.html";
    }
    @GetMapping("/xml-parser")
    public String  xmlParser(){
        return "xmleditor.html";
    }

    @GetMapping("/json-xml-converter")
    public ResponseEntity<Void> jsonXmlConverter() {
        return permanentRedirect("/json-to-xml");
    }

    @GetMapping("/xml-json-converter")
    public ResponseEntity<Void> xmlJSONParser() {
        return permanentRedirect("/xml-to-json");
    }

    // Old URLs move permanently, so search engines transfer their ranking to the new page
    private static ResponseEntity<Void> permanentRedirect(String path) {
        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY).header(HttpHeaders.LOCATION, path).build();
    }

    @GetMapping("/json-validator")
    public String jsonValidator() {
        return "json-validator.html";
    }

    @GetMapping("/json-viewer")
    public String jsonViewer() {
        return "json-viewer.html";
    }

    @GetMapping("/json-minifier")
    public String jsonMinifier() {
        return "json-minifier.html";
    }

    @GetMapping("/json-to-xml")
    public String jsonToXml() {
        return "json-to-xml.html";
    }

    @GetMapping("/xml-to-json")
    public String xmlToJson() {
        return "xml-to-json.html";
    }

    @GetMapping("/json-to-csv")
    public String jsonToCsv() {
        return "json-to-csv.html";
    }

    @GetMapping("/csv-viewer")
    public String csvViewer() {
        return "csvviewer.html";
    }

    @GetMapping("/csv-sql")
    public String csvSql() {
        return "csvsql.html";
    }

    @GetMapping("/excel-converter")
    public String excelConverter() {
        return "excelconv.html";
    }

    @GetMapping("/data-cleaner")
    public String dataCleaner() {
        return "datacleaner.html";
    }

    @GetMapping("/pivot-table")
    public String pivotTable() {
        return "pivot.html";
    }

    @GetMapping("/chart-maker")
    public String chartMaker() {
        return "chartmaker.html";
    }

    @GetMapping("/merge-csv")
    public String mergeCsv() {
        return "mergecsv.html";
    }

    @GetMapping("/csv-compare")
    public String csvCompare() {
        return "csvcompare.html";
    }

    @GetMapping("/statistics-calculator")
    public String statisticsCalculator() {
        return "statscalc.html";
    }

    @GetMapping("/image-to-text")
    public String imageToText() {
        return "imagetotext.html";
    }

    @GetMapping("/date-calculator")
    public String dateCalculator() {
        return "datecalc.html";
    }

    @GetMapping("/toml-converter")
    public String  tomlConverter(){
        return "tomconverter.html";
    }

    @GetMapping("/yaml-converter")
    public String  yamlConverter(){
        return "ymlconverter.html";
    }

    @GetMapping("/csv-converter")
    public String  csvConverter(){
        return "csvconverter.html";
    }

    @GetMapping("/health")
    public String  healthChecker(){
        return "health.html";
    }

    @GetMapping("/compare")
    public String compare() {
        return "compare.html";
    }

    @GetMapping("/jwt-decoder")
    public String jwtDecoder() {
        return "jwt.html";
    }

    @GetMapping("/encode-decode")
    public String encodeDecode() {
        return "encode.html";
    }

    @GetMapping("/json-schema")
    public String jsonSchema() {
        return "schema.html";
    }

    @GetMapping("/qr-code-generator")
    public String qrCodeGenerator() {
        return "qr.html";
    }

    @GetMapping("/tools")
    public String toolsDirectory() {
        return "tools.html";
    }

    @GetMapping("/regex-tester")
    public String regexTester() {
        return "regex.html";
    }

    @GetMapping("/sql-formatter")
    public String sqlFormatter() {
        return "sql.html";
    }

    @GetMapping("/cron-expression")
    public String cronExpression() {
        return "cron.html";
    }

    @GetMapping("/hash-generator")
    public String hashGenerator() {
        return "hash.html";
    }

    @GetMapping("/uuid-generator")
    public String uuidGenerator() {
        return "uuid.html";
    }

    @GetMapping("/password-generator")
    public String passwordGenerator() {
        return "password.html";
    }

    @GetMapping("/mock-data-generator")
    public String mockData() {
        return "mock.html";
    }

    @GetMapping("/curl-to-code")
    public String curlToCode() {
        return "curl.html";
    }

    @GetMapping("/text-diff")
    public String textDiff() {
        return "textdiff.html";
    }

    @GetMapping("/markdown-editor")
    public String markdownEditor() {
        return "markdown.html";
    }

    @GetMapping("/timestamp-converter")
    public String timestampConverter() {
        return "timestamp.html";
    }

    @GetMapping("/subnet-calculator")
    public String subnetCalculator() {
        return "subnet.html";
    }

    @GetMapping("/number-base-converter")
    public String numberBaseConverter() {
        return "numbase.html";
    }

    @GetMapping("/chmod-calculator")
    public String chmodCalculator() {
        return "chmod.html";
    }

    @GetMapping("/code-beautifier")
    public String codeBeautifier() {
        return "beautifier.html";
    }

    @GetMapping("/mapper")
    public String  objectMapper(){
        return "objectconverter.html";
    }

    // One page per target language, so each can rank for its own search ("json to java pojo" and so on)
    @GetMapping({"/json-to-java", "/json-to-typescript", "/json-to-go", "/json-to-python", "/json-to-csharp",
            "/json-to-kotlin"})
    public String jsonToLanguage(HttpServletRequest request) {
        return request.getRequestURI().substring(1) + ".html";
    }

    // Single-purpose pages for popular searches, each a preset of an existing tool
    @GetMapping({"/base64-decode", "/url-encode", "/json-escape", "/yaml-to-json", "/json-to-yaml"})
    public String intentPage(HttpServletRequest request) {
        return request.getRequestURI().substring(1) + ".html";
    }
    @GetMapping("/429")
    public String tooManyRequests() {
        return "429.html";
    }

    @GetMapping("/shared/{token}")
    @ResponseBody
    public ResponseEntity<?> accessData(@PathVariable String token) throws IOException {
        ShareMeta meta = cache.getIfPresent(token);
        if (meta != null && meta.getSourcePage() != null && !meta.getSourcePage().isBlank() && !meta.getSourcePage().equals("/share")) {
            return ResponseEntity.status(HttpStatus.FOUND)
                    .header(HttpHeaders.LOCATION, meta.getSourcePage() + "?drop=" + token)
                    .build();
        }

        ClassPathResource resource = new ClassPathResource("static/output.html");
        byte[] bytes = resource.getInputStream().readAllBytes();
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(bytes);
    }

    @GetMapping("/share")
    public String accessData(){
        return "share.html";
    }

}
