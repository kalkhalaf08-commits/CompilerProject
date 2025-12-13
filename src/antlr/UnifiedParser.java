// Generated from C:/Users/hp/IdeaProjects/Json/src/antlr/UnifiedParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class UnifiedParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		STYLE_OPEN=1, SCRIPT_JSON_OPEN=2, DOCTYPE=3, COMMENT=4, OPEN=5, TEXT=6, 
		NEWLINE=7, CR=8, WS=9, JINJA_EXPR=10, JINJA_STMT_IF=11, JINJA_STMT_ELSE=12, 
		JINJA_STMT_ENDIF=13, JINJA_STMT_FOR=14, JINJA_STMT_ENDFOR=15, JINJA_STMT_BLOCK=16, 
		JINJA_STMT_ENDBLOCK=17, JINJA_STMT_EXTENDS=18, JINJA_STMT=19, CLOSE=20, 
		SLASH=21, EQUALS=22, ATTR_VALUE=23, NAME=24, WS_TAG=25, FONT_FAMILY=26, 
		DIRECTION=27, BACKGROUND_COLOR=28, PADDING=29, MAX_WIDTH=30, MARGIN=31, 
		BACKGROUND=32, BORDER_RADIUS=33, BOX_SHADOW=34, TEXT_ALIGN=35, COLOR=36, 
		DISPLAY=37, MARGIN_TOP=38, WIDTH=39, BORDER=40, CURSOR=41, LIST_STYLE=42, 
		TEXT_DECORATION=43, MARGIN_BOTTOM=44, CLASS_SELECTOR=45, LBRACE=46, RBRACE=47, 
		COLON=48, SEMICOLON=49, DOT=50, HASH=51, FUNCTION=52, IDENTIFIER=53, VALUE=54, 
		WS_CSS=55, STYLE_CLOSE=56, LBRACE_JSON=57, RBRACE_JSON=58, LBRACKET=59, 
		RBRACKET=60, COLON_JSON=61, COMMA=62, TRUE=63, FALSE=64, NULL=65, STRING=66, 
		NUMBER=67, WS_JSON=68, SCRIPT_JSON_CLOSE=69, DOUBLE=70, INT=71;
	public static final int
		RULE_program = 0, RULE_htmlDocument = 1, RULE_doctype = 2, RULE_styleBlock = 3, 
		RULE_scriptJsonBlock = 4, RULE_misc = 5, RULE_element = 6, RULE_startTag = 7, 
		RULE_endTag = 8, RULE_selfClosingTag = 9, RULE_emptyTag = 10, RULE_content = 11, 
		RULE_attribute = 12, RULE_jinjaStmt = 13, RULE_jinjaIf = 14, RULE_jinjaFor = 15, 
		RULE_jinjaBlock = 16, RULE_jinjaExtends = 17, RULE_cssStylesheet = 18, 
		RULE_ruleSet = 19, RULE_selector = 20, RULE_simpleSelector = 21, RULE_elementSelector = 22, 
		RULE_pseudoClass = 23, RULE_declaration = 24, RULE_valueGroup = 25, RULE_property = 26, 
		RULE_jsonDocument = 27, RULE_value = 28, RULE_object = 29, RULE_pair = 30, 
		RULE_array = 31;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "htmlDocument", "doctype", "styleBlock", "scriptJsonBlock", 
			"misc", "element", "startTag", "endTag", "selfClosingTag", "emptyTag", 
			"content", "attribute", "jinjaStmt", "jinjaIf", "jinjaFor", "jinjaBlock", 
			"jinjaExtends", "cssStylesheet", "ruleSet", "selector", "simpleSelector", 
			"elementSelector", "pseudoClass", "declaration", "valueGroup", "property", 
			"jsonDocument", "value", "object", "pair", "array"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'<style>'", "'<script>'", null, null, "'<'", null, null, "'\\r'", 
			null, null, null, null, null, null, null, null, null, null, null, "'>'", 
			"'/'", "'='", null, null, null, "'font-family'", "'direction'", "'background-color'", 
			"'padding'", "'max-width'", "'margin'", "'background'", "'border-radius'", 
			"'box-shadow'", "'text-align'", "'color'", "'display'", "'margin-top'", 
			"'width'", "'border'", "'cursor'", "'list-style'", "'text-decoration'", 
			"'margin-bottom'", null, null, null, null, "';'", "'.'", "'#'", null, 
			null, null, null, "'</style>'", null, null, "'['", "']'", null, "','", 
			"'true'", "'false'", "'null'", null, null, null, "'</script>'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "STYLE_OPEN", "SCRIPT_JSON_OPEN", "DOCTYPE", "COMMENT", "OPEN", 
			"TEXT", "NEWLINE", "CR", "WS", "JINJA_EXPR", "JINJA_STMT_IF", "JINJA_STMT_ELSE", 
			"JINJA_STMT_ENDIF", "JINJA_STMT_FOR", "JINJA_STMT_ENDFOR", "JINJA_STMT_BLOCK", 
			"JINJA_STMT_ENDBLOCK", "JINJA_STMT_EXTENDS", "JINJA_STMT", "CLOSE", "SLASH", 
			"EQUALS", "ATTR_VALUE", "NAME", "WS_TAG", "FONT_FAMILY", "DIRECTION", 
			"BACKGROUND_COLOR", "PADDING", "MAX_WIDTH", "MARGIN", "BACKGROUND", "BORDER_RADIUS", 
			"BOX_SHADOW", "TEXT_ALIGN", "COLOR", "DISPLAY", "MARGIN_TOP", "WIDTH", 
			"BORDER", "CURSOR", "LIST_STYLE", "TEXT_DECORATION", "MARGIN_BOTTOM", 
			"CLASS_SELECTOR", "LBRACE", "RBRACE", "COLON", "SEMICOLON", "DOT", "HASH", 
			"FUNCTION", "IDENTIFIER", "VALUE", "WS_CSS", "STYLE_CLOSE", "LBRACE_JSON", 
			"RBRACE_JSON", "LBRACKET", "RBRACKET", "COLON_JSON", "COMMA", "TRUE", 
			"FALSE", "NULL", "STRING", "NUMBER", "WS_JSON", "SCRIPT_JSON_CLOSE", 
			"DOUBLE", "INT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "UnifiedParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public UnifiedParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(UnifiedParser.EOF, 0); }
		public List<HtmlDocumentContext> htmlDocument() {
			return getRuleContexts(HtmlDocumentContext.class);
		}
		public HtmlDocumentContext htmlDocument(int i) {
			return getRuleContext(HtmlDocumentContext.class,i);
		}
		public List<StyleBlockContext> styleBlock() {
			return getRuleContexts(StyleBlockContext.class);
		}
		public StyleBlockContext styleBlock(int i) {
			return getRuleContext(StyleBlockContext.class,i);
		}
		public List<ScriptJsonBlockContext> scriptJsonBlock() {
			return getRuleContexts(ScriptJsonBlockContext.class);
		}
		public ScriptJsonBlockContext scriptJsonBlock(int i) {
			return getRuleContext(ScriptJsonBlockContext.class,i);
		}
		public List<CssStylesheetContext> cssStylesheet() {
			return getRuleContexts(CssStylesheetContext.class);
		}
		public CssStylesheetContext cssStylesheet(int i) {
			return getRuleContext(CssStylesheetContext.class,i);
		}
		public List<JsonDocumentContext> jsonDocument() {
			return getRuleContexts(JsonDocumentContext.class);
		}
		public JsonDocumentContext jsonDocument(int i) {
			return getRuleContext(JsonDocumentContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(69); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				setState(69);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DOCTYPE:
				case OPEN:
				case TEXT:
				case NEWLINE:
				case JINJA_EXPR:
				case JINJA_STMT_IF:
				case JINJA_STMT_FOR:
				case JINJA_STMT_BLOCK:
				case JINJA_STMT_EXTENDS:
				case JINJA_STMT:
					{
					setState(64);
					htmlDocument();
					}
					break;
				case STYLE_OPEN:
					{
					setState(65);
					styleBlock();
					}
					break;
				case SCRIPT_JSON_OPEN:
					{
					setState(66);
					scriptJsonBlock();
					}
					break;
				case CLASS_SELECTOR:
				case IDENTIFIER:
					{
					setState(67);
					cssStylesheet();
					}
					break;
				case LBRACE_JSON:
				case LBRACKET:
					{
					setState(68);
					jsonDocument();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(71); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 729618324006980846L) != 0) );
			setState(73);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlDocumentContext extends ParserRuleContext {
		public List<DoctypeContext> doctype() {
			return getRuleContexts(DoctypeContext.class);
		}
		public DoctypeContext doctype(int i) {
			return getRuleContext(DoctypeContext.class,i);
		}
		public List<ElementContext> element() {
			return getRuleContexts(ElementContext.class);
		}
		public ElementContext element(int i) {
			return getRuleContext(ElementContext.class,i);
		}
		public List<MiscContext> misc() {
			return getRuleContexts(MiscContext.class);
		}
		public MiscContext misc(int i) {
			return getRuleContext(MiscContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(UnifiedParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(UnifiedParser.NEWLINE, i);
		}
		public HtmlDocumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlDocument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterHtmlDocument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitHtmlDocument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitHtmlDocument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlDocumentContext htmlDocument() throws RecognitionException {
		HtmlDocumentContext _localctx = new HtmlDocumentContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_htmlDocument);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(79); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					setState(79);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case DOCTYPE:
						{
						setState(75);
						doctype();
						}
						break;
					case OPEN:
						{
						setState(76);
						element();
						}
						break;
					case TEXT:
					case JINJA_EXPR:
					case JINJA_STMT_IF:
					case JINJA_STMT_FOR:
					case JINJA_STMT_BLOCK:
					case JINJA_STMT_EXTENDS:
					case JINJA_STMT:
						{
						setState(77);
						misc();
						}
						break;
					case NEWLINE:
						{
						setState(78);
						match(NEWLINE);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(81); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DoctypeContext extends ParserRuleContext {
		public TerminalNode DOCTYPE() { return getToken(UnifiedParser.DOCTYPE, 0); }
		public DoctypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_doctype; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterDoctype(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitDoctype(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitDoctype(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DoctypeContext doctype() throws RecognitionException {
		DoctypeContext _localctx = new DoctypeContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_doctype);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(83);
			match(DOCTYPE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StyleBlockContext extends ParserRuleContext {
		public TerminalNode STYLE_OPEN() { return getToken(UnifiedParser.STYLE_OPEN, 0); }
		public CssStylesheetContext cssStylesheet() {
			return getRuleContext(CssStylesheetContext.class,0);
		}
		public List<TerminalNode> STYLE_CLOSE() { return getTokens(UnifiedParser.STYLE_CLOSE); }
		public TerminalNode STYLE_CLOSE(int i) {
			return getToken(UnifiedParser.STYLE_CLOSE, i);
		}
		public StyleBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_styleBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterStyleBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitStyleBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitStyleBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StyleBlockContext styleBlock() throws RecognitionException {
		StyleBlockContext _localctx = new StyleBlockContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_styleBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			match(STYLE_OPEN);
			setState(87);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,4,_ctx) ) {
			case 1:
				{
				setState(86);
				cssStylesheet();
				}
				break;
			}
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==STYLE_CLOSE) {
				{
				{
				setState(89);
				match(STYLE_CLOSE);
				}
				}
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ScriptJsonBlockContext extends ParserRuleContext {
		public TerminalNode SCRIPT_JSON_OPEN() { return getToken(UnifiedParser.SCRIPT_JSON_OPEN, 0); }
		public TerminalNode SCRIPT_JSON_CLOSE() { return getToken(UnifiedParser.SCRIPT_JSON_CLOSE, 0); }
		public JsonDocumentContext jsonDocument() {
			return getRuleContext(JsonDocumentContext.class,0);
		}
		public ScriptJsonBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_scriptJsonBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterScriptJsonBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitScriptJsonBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitScriptJsonBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ScriptJsonBlockContext scriptJsonBlock() throws RecognitionException {
		ScriptJsonBlockContext _localctx = new ScriptJsonBlockContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_scriptJsonBlock);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(95);
			match(SCRIPT_JSON_OPEN);
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LBRACE_JSON || _la==LBRACKET) {
				{
				setState(96);
				jsonDocument();
				}
			}

			setState(99);
			match(SCRIPT_JSON_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MiscContext extends ParserRuleContext {
		public TerminalNode TEXT() { return getToken(UnifiedParser.TEXT, 0); }
		public TerminalNode JINJA_EXPR() { return getToken(UnifiedParser.JINJA_EXPR, 0); }
		public JinjaStmtContext jinjaStmt() {
			return getRuleContext(JinjaStmtContext.class,0);
		}
		public MiscContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_misc; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterMisc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitMisc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitMisc(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MiscContext misc() throws RecognitionException {
		MiscContext _localctx = new MiscContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_misc);
		try {
			setState(104);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TEXT:
				enterOuterAlt(_localctx, 1);
				{
				setState(101);
				match(TEXT);
				}
				break;
			case JINJA_EXPR:
				enterOuterAlt(_localctx, 2);
				{
				setState(102);
				match(JINJA_EXPR);
				}
				break;
			case JINJA_STMT_IF:
			case JINJA_STMT_FOR:
			case JINJA_STMT_BLOCK:
			case JINJA_STMT_EXTENDS:
			case JINJA_STMT:
				enterOuterAlt(_localctx, 3);
				{
				setState(103);
				jinjaStmt();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElementContext extends ParserRuleContext {
		public ElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_element; }
	 
		public ElementContext() { }
		public void copyFrom(ElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingElementContext extends ElementContext {
		public SelfClosingTagContext selfClosingTag() {
			return getRuleContext(SelfClosingTagContext.class,0);
		}
		public SelfClosingElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterSelfClosingElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitSelfClosingElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitSelfClosingElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyTagElementContext extends ElementContext {
		public EmptyTagContext emptyTag() {
			return getRuleContext(EmptyTagContext.class,0);
		}
		public EmptyTagElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterEmptyTagElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitEmptyTagElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitEmptyTagElement(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NormalElementContext extends ElementContext {
		public StartTagContext startTag() {
			return getRuleContext(StartTagContext.class,0);
		}
		public ContentContext content() {
			return getRuleContext(ContentContext.class,0);
		}
		public EndTagContext endTag() {
			return getRuleContext(EndTagContext.class,0);
		}
		public NormalElementContext(ElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterNormalElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitNormalElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitNormalElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementContext element() throws RecognitionException {
		ElementContext _localctx = new ElementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_element);
		try {
			setState(112);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,8,_ctx) ) {
			case 1:
				_localctx = new NormalElementContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(106);
				startTag();
				setState(107);
				content();
				setState(108);
				endTag();
				}
				break;
			case 2:
				_localctx = new SelfClosingElementContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(110);
				selfClosingTag();
				}
				break;
			case 3:
				_localctx = new EmptyTagElementContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(111);
				emptyTag();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartTagContext extends ParserRuleContext {
		public TerminalNode OPEN() { return getToken(UnifiedParser.OPEN, 0); }
		public TerminalNode NAME() { return getToken(UnifiedParser.NAME, 0); }
		public TerminalNode CLOSE() { return getToken(UnifiedParser.CLOSE, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public StartTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_startTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterStartTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitStartTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitStartTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StartTagContext startTag() throws RecognitionException {
		StartTagContext _localctx = new StartTagContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_startTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(114);
			match(OPEN);
			setState(115);
			match(NAME);
			setState(119);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NAME) {
				{
				{
				setState(116);
				attribute();
				}
				}
				setState(121);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(122);
			match(CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndTagContext extends ParserRuleContext {
		public TerminalNode OPEN() { return getToken(UnifiedParser.OPEN, 0); }
		public TerminalNode SLASH() { return getToken(UnifiedParser.SLASH, 0); }
		public TerminalNode NAME() { return getToken(UnifiedParser.NAME, 0); }
		public TerminalNode CLOSE() { return getToken(UnifiedParser.CLOSE, 0); }
		public EndTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterEndTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitEndTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitEndTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndTagContext endTag() throws RecognitionException {
		EndTagContext _localctx = new EndTagContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_endTag);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			match(OPEN);
			setState(125);
			match(SLASH);
			setState(126);
			match(NAME);
			setState(127);
			match(CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingTagContext extends ParserRuleContext {
		public TerminalNode OPEN() { return getToken(UnifiedParser.OPEN, 0); }
		public TerminalNode NAME() { return getToken(UnifiedParser.NAME, 0); }
		public TerminalNode SLASH() { return getToken(UnifiedParser.SLASH, 0); }
		public TerminalNode CLOSE() { return getToken(UnifiedParser.CLOSE, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public SelfClosingTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterSelfClosingTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitSelfClosingTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitSelfClosingTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingTagContext selfClosingTag() throws RecognitionException {
		SelfClosingTagContext _localctx = new SelfClosingTagContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_selfClosingTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(129);
			match(OPEN);
			setState(130);
			match(NAME);
			setState(134);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NAME) {
				{
				{
				setState(131);
				attribute();
				}
				}
				setState(136);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(137);
			match(SLASH);
			setState(138);
			match(CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EmptyTagContext extends ParserRuleContext {
		public TerminalNode OPEN() { return getToken(UnifiedParser.OPEN, 0); }
		public TerminalNode NAME() { return getToken(UnifiedParser.NAME, 0); }
		public TerminalNode CLOSE() { return getToken(UnifiedParser.CLOSE, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public EmptyTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_emptyTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterEmptyTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitEmptyTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitEmptyTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EmptyTagContext emptyTag() throws RecognitionException {
		EmptyTagContext _localctx = new EmptyTagContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_emptyTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			match(OPEN);
			setState(141);
			match(NAME);
			setState(145);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NAME) {
				{
				{
				setState(142);
				attribute();
				}
				}
				setState(147);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(148);
			match(CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContentContext extends ParserRuleContext {
		public List<ElementContext> element() {
			return getRuleContexts(ElementContext.class);
		}
		public ElementContext element(int i) {
			return getRuleContext(ElementContext.class,i);
		}
		public List<MiscContext> misc() {
			return getRuleContexts(MiscContext.class);
		}
		public MiscContext misc(int i) {
			return getRuleContext(MiscContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(UnifiedParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(UnifiedParser.NEWLINE, i);
		}
		public ContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_content; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ContentContext content() throws RecognitionException {
		ContentContext _localctx = new ContentContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_content);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(155);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(153);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case OPEN:
						{
						setState(150);
						element();
						}
						break;
					case TEXT:
					case JINJA_EXPR:
					case JINJA_STMT_IF:
					case JINJA_STMT_FOR:
					case JINJA_STMT_BLOCK:
					case JINJA_STMT_EXTENDS:
					case JINJA_STMT:
						{
						setState(151);
						misc();
						}
						break;
					case NEWLINE:
						{
						setState(152);
						match(NEWLINE);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(157);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,13,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeContext extends ParserRuleContext {
		public TerminalNode NAME() { return getToken(UnifiedParser.NAME, 0); }
		public TerminalNode EQUALS() { return getToken(UnifiedParser.EQUALS, 0); }
		public TerminalNode ATTR_VALUE() { return getToken(UnifiedParser.ATTR_VALUE, 0); }
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_attribute);
		try {
			setState(162);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(158);
				match(NAME);
				setState(159);
				match(EQUALS);
				setState(160);
				match(ATTR_VALUE);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(161);
				match(NAME);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaStmtContext extends ParserRuleContext {
		public JinjaIfContext jinjaIf() {
			return getRuleContext(JinjaIfContext.class,0);
		}
		public JinjaForContext jinjaFor() {
			return getRuleContext(JinjaForContext.class,0);
		}
		public JinjaBlockContext jinjaBlock() {
			return getRuleContext(JinjaBlockContext.class,0);
		}
		public JinjaExtendsContext jinjaExtends() {
			return getRuleContext(JinjaExtendsContext.class,0);
		}
		public TerminalNode JINJA_STMT() { return getToken(UnifiedParser.JINJA_STMT, 0); }
		public JinjaStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterJinjaStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitJinjaStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitJinjaStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaStmtContext jinjaStmt() throws RecognitionException {
		JinjaStmtContext _localctx = new JinjaStmtContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_jinjaStmt);
		try {
			setState(169);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case JINJA_STMT_IF:
				enterOuterAlt(_localctx, 1);
				{
				setState(164);
				jinjaIf();
				}
				break;
			case JINJA_STMT_FOR:
				enterOuterAlt(_localctx, 2);
				{
				setState(165);
				jinjaFor();
				}
				break;
			case JINJA_STMT_BLOCK:
				enterOuterAlt(_localctx, 3);
				{
				setState(166);
				jinjaBlock();
				}
				break;
			case JINJA_STMT_EXTENDS:
				enterOuterAlt(_localctx, 4);
				{
				setState(167);
				jinjaExtends();
				}
				break;
			case JINJA_STMT:
				enterOuterAlt(_localctx, 5);
				{
				setState(168);
				match(JINJA_STMT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaIfContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_IF() { return getToken(UnifiedParser.JINJA_STMT_IF, 0); }
		public ContentContext content() {
			return getRuleContext(ContentContext.class,0);
		}
		public TerminalNode JINJA_STMT_ENDIF() { return getToken(UnifiedParser.JINJA_STMT_ENDIF, 0); }
		public JinjaIfContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaIf; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterJinjaIf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitJinjaIf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitJinjaIf(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaIfContext jinjaIf() throws RecognitionException {
		JinjaIfContext _localctx = new JinjaIfContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_jinjaIf);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(171);
			match(JINJA_STMT_IF);
			setState(172);
			content();
			setState(173);
			match(JINJA_STMT_ENDIF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaForContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_FOR() { return getToken(UnifiedParser.JINJA_STMT_FOR, 0); }
		public List<ContentContext> content() {
			return getRuleContexts(ContentContext.class);
		}
		public ContentContext content(int i) {
			return getRuleContext(ContentContext.class,i);
		}
		public TerminalNode JINJA_STMT_ENDFOR() { return getToken(UnifiedParser.JINJA_STMT_ENDFOR, 0); }
		public TerminalNode JINJA_STMT_ELSE() { return getToken(UnifiedParser.JINJA_STMT_ELSE, 0); }
		public JinjaForContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaFor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterJinjaFor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitJinjaFor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitJinjaFor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaForContext jinjaFor() throws RecognitionException {
		JinjaForContext _localctx = new JinjaForContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_jinjaFor);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(175);
			match(JINJA_STMT_FOR);
			setState(176);
			content();
			setState(179);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==JINJA_STMT_ELSE) {
				{
				setState(177);
				match(JINJA_STMT_ELSE);
				setState(178);
				content();
				}
			}

			setState(181);
			match(JINJA_STMT_ENDFOR);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaBlockContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_BLOCK() { return getToken(UnifiedParser.JINJA_STMT_BLOCK, 0); }
		public ContentContext content() {
			return getRuleContext(ContentContext.class,0);
		}
		public TerminalNode JINJA_STMT_ENDBLOCK() { return getToken(UnifiedParser.JINJA_STMT_ENDBLOCK, 0); }
		public JinjaBlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaBlock; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterJinjaBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitJinjaBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitJinjaBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaBlockContext jinjaBlock() throws RecognitionException {
		JinjaBlockContext _localctx = new JinjaBlockContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_jinjaBlock);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(183);
			match(JINJA_STMT_BLOCK);
			setState(184);
			content();
			setState(185);
			match(JINJA_STMT_ENDBLOCK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JinjaExtendsContext extends ParserRuleContext {
		public TerminalNode JINJA_STMT_EXTENDS() { return getToken(UnifiedParser.JINJA_STMT_EXTENDS, 0); }
		public JinjaExtendsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jinjaExtends; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterJinjaExtends(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitJinjaExtends(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitJinjaExtends(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JinjaExtendsContext jinjaExtends() throws RecognitionException {
		JinjaExtendsContext _localctx = new JinjaExtendsContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_jinjaExtends);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(187);
			match(JINJA_STMT_EXTENDS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssStylesheetContext extends ParserRuleContext {
		public List<RuleSetContext> ruleSet() {
			return getRuleContexts(RuleSetContext.class);
		}
		public RuleSetContext ruleSet(int i) {
			return getRuleContext(RuleSetContext.class,i);
		}
		public CssStylesheetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssStylesheet; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterCssStylesheet(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitCssStylesheet(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitCssStylesheet(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssStylesheetContext cssStylesheet() throws RecognitionException {
		CssStylesheetContext _localctx = new CssStylesheetContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_cssStylesheet);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(190); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(189);
					ruleSet();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(192); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,17,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RuleSetContext extends ParserRuleContext {
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class,0);
		}
		public TerminalNode LBRACE() { return getToken(UnifiedParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(UnifiedParser.RBRACE, 0); }
		public List<DeclarationContext> declaration() {
			return getRuleContexts(DeclarationContext.class);
		}
		public DeclarationContext declaration(int i) {
			return getRuleContext(DeclarationContext.class,i);
		}
		public RuleSetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ruleSet; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterRuleSet(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitRuleSet(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitRuleSet(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RuleSetContext ruleSet() throws RecognitionException {
		RuleSetContext _localctx = new RuleSetContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_ruleSet);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(194);
			selector();
			setState(195);
			match(LBRACE);
			setState(199);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 35184304979968L) != 0)) {
				{
				{
				setState(196);
				declaration();
				}
				}
				setState(201);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(202);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorContext extends ParserRuleContext {
		public List<SimpleSelectorContext> simpleSelector() {
			return getRuleContexts(SimpleSelectorContext.class);
		}
		public SimpleSelectorContext simpleSelector(int i) {
			return getRuleContext(SimpleSelectorContext.class,i);
		}
		public SelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorContext selector() throws RecognitionException {
		SelectorContext _localctx = new SelectorContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_selector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(204);
			simpleSelector();
			setState(208);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CLASS_SELECTOR || _la==IDENTIFIER) {
				{
				{
				setState(205);
				simpleSelector();
				}
				}
				setState(210);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SimpleSelectorContext extends ParserRuleContext {
		public ElementSelectorContext elementSelector() {
			return getRuleContext(ElementSelectorContext.class,0);
		}
		public PseudoClassContext pseudoClass() {
			return getRuleContext(PseudoClassContext.class,0);
		}
		public SimpleSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_simpleSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterSimpleSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitSimpleSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitSimpleSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SimpleSelectorContext simpleSelector() throws RecognitionException {
		SimpleSelectorContext _localctx = new SimpleSelectorContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_simpleSelector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(211);
			elementSelector();
			setState(213);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(212);
				pseudoClass();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElementSelectorContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(UnifiedParser.IDENTIFIER, 0); }
		public TerminalNode CLASS_SELECTOR() { return getToken(UnifiedParser.CLASS_SELECTOR, 0); }
		public ElementSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_elementSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterElementSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitElementSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitElementSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementSelectorContext elementSelector() throws RecognitionException {
		ElementSelectorContext _localctx = new ElementSelectorContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_elementSelector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(215);
			_la = _input.LA(1);
			if ( !(_la==CLASS_SELECTOR || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PseudoClassContext extends ParserRuleContext {
		public TerminalNode COLON() { return getToken(UnifiedParser.COLON, 0); }
		public TerminalNode IDENTIFIER() { return getToken(UnifiedParser.IDENTIFIER, 0); }
		public PseudoClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pseudoClass; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterPseudoClass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitPseudoClass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitPseudoClass(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PseudoClassContext pseudoClass() throws RecognitionException {
		PseudoClassContext _localctx = new PseudoClassContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_pseudoClass);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(217);
			match(COLON);
			setState(218);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public PropertyContext property() {
			return getRuleContext(PropertyContext.class,0);
		}
		public TerminalNode COLON() { return getToken(UnifiedParser.COLON, 0); }
		public ValueGroupContext valueGroup() {
			return getRuleContext(ValueGroupContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(UnifiedParser.SEMICOLON, 0); }
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(220);
			property();
			setState(221);
			match(COLON);
			setState(222);
			valueGroup();
			setState(223);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueGroupContext extends ParserRuleContext {
		public List<TerminalNode> VALUE() { return getTokens(UnifiedParser.VALUE); }
		public TerminalNode VALUE(int i) {
			return getToken(UnifiedParser.VALUE, i);
		}
		public List<TerminalNode> IDENTIFIER() { return getTokens(UnifiedParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(UnifiedParser.IDENTIFIER, i);
		}
		public List<TerminalNode> HASH() { return getTokens(UnifiedParser.HASH); }
		public TerminalNode HASH(int i) {
			return getToken(UnifiedParser.HASH, i);
		}
		public List<TerminalNode> DOT() { return getTokens(UnifiedParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(UnifiedParser.DOT, i);
		}
		public List<TerminalNode> COLON() { return getTokens(UnifiedParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(UnifiedParser.COLON, i);
		}
		public List<TerminalNode> CLASS_SELECTOR() { return getTokens(UnifiedParser.CLASS_SELECTOR); }
		public TerminalNode CLASS_SELECTOR(int i) {
			return getToken(UnifiedParser.CLASS_SELECTOR, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(UnifiedParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(UnifiedParser.NUMBER, i);
		}
		public List<TerminalNode> STRING() { return getTokens(UnifiedParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(UnifiedParser.STRING, i);
		}
		public List<TerminalNode> FUNCTION() { return getTokens(UnifiedParser.FUNCTION); }
		public TerminalNode FUNCTION(int i) {
			return getToken(UnifiedParser.FUNCTION, i);
		}
		public ValueGroupContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valueGroup; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterValueGroup(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitValueGroup(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitValueGroup(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueGroupContext valueGroup() throws RecognitionException {
		ValueGroupContext _localctx = new ValueGroupContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_valueGroup);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(226); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(225);
				_la = _input.LA(1);
				if ( !(((((_la - 45)) & ~0x3f) == 0 && ((1L << (_la - 45)) & 6292457L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(228); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( ((((_la - 45)) & ~0x3f) == 0 && ((1L << (_la - 45)) & 6292457L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyContext extends ParserRuleContext {
		public TerminalNode FONT_FAMILY() { return getToken(UnifiedParser.FONT_FAMILY, 0); }
		public TerminalNode DIRECTION() { return getToken(UnifiedParser.DIRECTION, 0); }
		public TerminalNode BACKGROUND_COLOR() { return getToken(UnifiedParser.BACKGROUND_COLOR, 0); }
		public TerminalNode PADDING() { return getToken(UnifiedParser.PADDING, 0); }
		public TerminalNode MAX_WIDTH() { return getToken(UnifiedParser.MAX_WIDTH, 0); }
		public TerminalNode MARGIN() { return getToken(UnifiedParser.MARGIN, 0); }
		public TerminalNode BACKGROUND() { return getToken(UnifiedParser.BACKGROUND, 0); }
		public TerminalNode BORDER_RADIUS() { return getToken(UnifiedParser.BORDER_RADIUS, 0); }
		public TerminalNode BOX_SHADOW() { return getToken(UnifiedParser.BOX_SHADOW, 0); }
		public TerminalNode TEXT_ALIGN() { return getToken(UnifiedParser.TEXT_ALIGN, 0); }
		public TerminalNode COLOR() { return getToken(UnifiedParser.COLOR, 0); }
		public TerminalNode DISPLAY() { return getToken(UnifiedParser.DISPLAY, 0); }
		public TerminalNode MARGIN_TOP() { return getToken(UnifiedParser.MARGIN_TOP, 0); }
		public TerminalNode WIDTH() { return getToken(UnifiedParser.WIDTH, 0); }
		public TerminalNode BORDER() { return getToken(UnifiedParser.BORDER, 0); }
		public TerminalNode CURSOR() { return getToken(UnifiedParser.CURSOR, 0); }
		public TerminalNode LIST_STYLE() { return getToken(UnifiedParser.LIST_STYLE, 0); }
		public TerminalNode TEXT_DECORATION() { return getToken(UnifiedParser.TEXT_DECORATION, 0); }
		public TerminalNode MARGIN_BOTTOM() { return getToken(UnifiedParser.MARGIN_BOTTOM, 0); }
		public PropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyContext property() throws RecognitionException {
		PropertyContext _localctx = new PropertyContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_property);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(230);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 35184304979968L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JsonDocumentContext extends ParserRuleContext {
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public JsonDocumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jsonDocument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterJsonDocument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitJsonDocument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitJsonDocument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsonDocumentContext jsonDocument() throws RecognitionException {
		JsonDocumentContext _localctx = new JsonDocumentContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_jsonDocument);
		try {
			setState(234);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACE_JSON:
				enterOuterAlt(_localctx, 1);
				{
				setState(232);
				object();
				}
				break;
			case LBRACKET:
				enterOuterAlt(_localctx, 2);
				{
				setState(233);
				array();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
	 
		public ValueContext() { }
		public void copyFrom(ValueContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IntegerContext extends ValueContext {
		public TerminalNode INT() { return getToken(UnifiedParser.INT, 0); }
		public IntegerContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterInteger(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitInteger(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitInteger(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NullContext extends ValueContext {
		public TerminalNode NULL() { return getToken(UnifiedParser.NULL, 0); }
		public NullContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterNull(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitNull(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitNull(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectValueContext extends ValueContext {
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public ObjectValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterObjectValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitObjectValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitObjectValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BoolContext extends ValueContext {
		public TerminalNode TRUE() { return getToken(UnifiedParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(UnifiedParser.FALSE, 0); }
		public BoolContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterBool(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitBool(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitBool(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class StringContext extends ValueContext {
		public TerminalNode STRING() { return getToken(UnifiedParser.STRING, 0); }
		public StringContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitString(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayValueContext extends ValueContext {
		public ArrayContext array() {
			return getRuleContext(ArrayContext.class,0);
		}
		public ArrayValueContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterArrayValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitArrayValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitArrayValue(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DoubleContext extends ValueContext {
		public TerminalNode DOUBLE() { return getToken(UnifiedParser.DOUBLE, 0); }
		public DoubleContext(ValueContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterDouble(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitDouble(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitDouble(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_value);
		try {
			setState(244);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LBRACKET:
				_localctx = new ArrayValueContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(236);
				array();
				}
				break;
			case DOUBLE:
				_localctx = new DoubleContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(237);
				match(DOUBLE);
				}
				break;
			case INT:
				_localctx = new IntegerContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(238);
				match(INT);
				}
				break;
			case STRING:
				_localctx = new StringContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(239);
				match(STRING);
				}
				break;
			case LBRACE_JSON:
				_localctx = new ObjectValueContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(240);
				object();
				}
				break;
			case TRUE:
				_localctx = new BoolContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(241);
				match(TRUE);
				}
				break;
			case FALSE:
				_localctx = new BoolContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(242);
				match(FALSE);
				}
				break;
			case NULL:
				_localctx = new NullContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(243);
				match(NULL);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectContext extends ParserRuleContext {
		public TerminalNode LBRACE_JSON() { return getToken(UnifiedParser.LBRACE_JSON, 0); }
		public TerminalNode RBRACE_JSON() { return getToken(UnifiedParser.RBRACE_JSON, 0); }
		public List<PairContext> pair() {
			return getRuleContexts(PairContext.class);
		}
		public PairContext pair(int i) {
			return getRuleContext(PairContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(UnifiedParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(UnifiedParser.COMMA, i);
		}
		public ObjectContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_object; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterObject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitObject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitObject(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectContext object() throws RecognitionException {
		ObjectContext _localctx = new ObjectContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_object);
		int _la;
		try {
			setState(260);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,26,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(246);
				match(LBRACE_JSON);
				setState(255);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==STRING) {
					{
					setState(247);
					pair();
					setState(252);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(248);
						match(COMMA);
						setState(249);
						pair();
						}
						}
						setState(254);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(257);
				match(RBRACE_JSON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(258);
				match(LBRACE_JSON);
				setState(259);
				match(RBRACE_JSON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PairContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(UnifiedParser.STRING, 0); }
		public TerminalNode COLON_JSON() { return getToken(UnifiedParser.COLON_JSON, 0); }
		public ValueContext value() {
			return getRuleContext(ValueContext.class,0);
		}
		public PairContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pair; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterPair(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitPair(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitPair(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PairContext pair() throws RecognitionException {
		PairContext _localctx = new PairContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_pair);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(262);
			match(STRING);
			setState(263);
			match(COLON_JSON);
			setState(264);
			value();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayContext extends ParserRuleContext {
		public TerminalNode LBRACKET() { return getToken(UnifiedParser.LBRACKET, 0); }
		public TerminalNode RBRACKET() { return getToken(UnifiedParser.RBRACKET, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(UnifiedParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(UnifiedParser.COMMA, i);
		}
		public ArrayContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).enterArray(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof UnifiedParserListener ) ((UnifiedParserListener)listener).exitArray(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof UnifiedParserVisitor ) return ((UnifiedParserVisitor<? extends T>)visitor).visitArray(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayContext array() throws RecognitionException {
		ArrayContext _localctx = new ArrayContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_array);
		int _la;
		try {
			setState(280);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,29,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(266);
				match(LBRACKET);
				setState(275);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 57)) & ~0x3f) == 0 && ((1L << (_la - 57)) & 25541L) != 0)) {
					{
					setState(267);
					value();
					setState(272);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(268);
						match(COMMA);
						setState(269);
						value();
						}
						}
						setState(274);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(277);
				match(RBRACKET);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(278);
				match(LBRACKET);
				setState(279);
				match(RBRACKET);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001G\u011b\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0004\u0000F\b\u0000\u000b\u0000\f\u0000G\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0004\u0001P\b"+
		"\u0001\u000b\u0001\f\u0001Q\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0003\u0003X\b\u0003\u0001\u0003\u0005\u0003[\b\u0003\n\u0003\f"+
		"\u0003^\t\u0003\u0001\u0004\u0001\u0004\u0003\u0004b\b\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005i\b\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0003\u0006q\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007"+
		"v\b\u0007\n\u0007\f\u0007y\t\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0005\t\u0085\b\t\n"+
		"\t\f\t\u0088\t\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0005"+
		"\n\u0090\b\n\n\n\f\n\u0093\t\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0005\u000b\u009a\b\u000b\n\u000b\f\u000b\u009d\t\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0003\f\u00a3\b\f\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0003\r\u00aa\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u00b4"+
		"\b\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0011\u0001\u0011\u0001\u0012\u0004\u0012\u00bf\b\u0012\u000b"+
		"\u0012\f\u0012\u00c0\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u00c6"+
		"\b\u0013\n\u0013\f\u0013\u00c9\t\u0013\u0001\u0013\u0001\u0013\u0001\u0014"+
		"\u0001\u0014\u0005\u0014\u00cf\b\u0014\n\u0014\f\u0014\u00d2\t\u0014\u0001"+
		"\u0015\u0001\u0015\u0003\u0015\u00d6\b\u0015\u0001\u0016\u0001\u0016\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0019\u0004\u0019\u00e3\b\u0019\u000b\u0019\f"+
		"\u0019\u00e4\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0003\u001b"+
		"\u00eb\b\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u00f5\b\u001c\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u00fb\b\u001d\n\u001d"+
		"\f\u001d\u00fe\t\u001d\u0003\u001d\u0100\b\u001d\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0003\u001d\u0105\b\u001d\u0001\u001e\u0001\u001e\u0001\u001e"+
		"\u0001\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0005\u001f"+
		"\u010f\b\u001f\n\u001f\f\u001f\u0112\t\u001f\u0003\u001f\u0114\b\u001f"+
		"\u0001\u001f\u0001\u001f\u0001\u001f\u0003\u001f\u0119\b\u001f\u0001\u001f"+
		"\u0000\u0000 \u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e \"$&(*,.02468:<>\u0000\u0003\u0002\u0000--55"+
		"\u0004\u0000--0026BC\u0001\u0000\u001a,\u0129\u0000E\u0001\u0000\u0000"+
		"\u0000\u0002O\u0001\u0000\u0000\u0000\u0004S\u0001\u0000\u0000\u0000\u0006"+
		"U\u0001\u0000\u0000\u0000\b_\u0001\u0000\u0000\u0000\nh\u0001\u0000\u0000"+
		"\u0000\fp\u0001\u0000\u0000\u0000\u000er\u0001\u0000\u0000\u0000\u0010"+
		"|\u0001\u0000\u0000\u0000\u0012\u0081\u0001\u0000\u0000\u0000\u0014\u008c"+
		"\u0001\u0000\u0000\u0000\u0016\u009b\u0001\u0000\u0000\u0000\u0018\u00a2"+
		"\u0001\u0000\u0000\u0000\u001a\u00a9\u0001\u0000\u0000\u0000\u001c\u00ab"+
		"\u0001\u0000\u0000\u0000\u001e\u00af\u0001\u0000\u0000\u0000 \u00b7\u0001"+
		"\u0000\u0000\u0000\"\u00bb\u0001\u0000\u0000\u0000$\u00be\u0001\u0000"+
		"\u0000\u0000&\u00c2\u0001\u0000\u0000\u0000(\u00cc\u0001\u0000\u0000\u0000"+
		"*\u00d3\u0001\u0000\u0000\u0000,\u00d7\u0001\u0000\u0000\u0000.\u00d9"+
		"\u0001\u0000\u0000\u00000\u00dc\u0001\u0000\u0000\u00002\u00e2\u0001\u0000"+
		"\u0000\u00004\u00e6\u0001\u0000\u0000\u00006\u00ea\u0001\u0000\u0000\u0000"+
		"8\u00f4\u0001\u0000\u0000\u0000:\u0104\u0001\u0000\u0000\u0000<\u0106"+
		"\u0001\u0000\u0000\u0000>\u0118\u0001\u0000\u0000\u0000@F\u0003\u0002"+
		"\u0001\u0000AF\u0003\u0006\u0003\u0000BF\u0003\b\u0004\u0000CF\u0003$"+
		"\u0012\u0000DF\u00036\u001b\u0000E@\u0001\u0000\u0000\u0000EA\u0001\u0000"+
		"\u0000\u0000EB\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000\u0000ED\u0001"+
		"\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GE\u0001\u0000\u0000\u0000"+
		"GH\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000IJ\u0005\u0000\u0000"+
		"\u0001J\u0001\u0001\u0000\u0000\u0000KP\u0003\u0004\u0002\u0000LP\u0003"+
		"\f\u0006\u0000MP\u0003\n\u0005\u0000NP\u0005\u0007\u0000\u0000OK\u0001"+
		"\u0000\u0000\u0000OL\u0001\u0000\u0000\u0000OM\u0001\u0000\u0000\u0000"+
		"ON\u0001\u0000\u0000\u0000PQ\u0001\u0000\u0000\u0000QO\u0001\u0000\u0000"+
		"\u0000QR\u0001\u0000\u0000\u0000R\u0003\u0001\u0000\u0000\u0000ST\u0005"+
		"\u0003\u0000\u0000T\u0005\u0001\u0000\u0000\u0000UW\u0005\u0001\u0000"+
		"\u0000VX\u0003$\u0012\u0000WV\u0001\u0000\u0000\u0000WX\u0001\u0000\u0000"+
		"\u0000X\\\u0001\u0000\u0000\u0000Y[\u00058\u0000\u0000ZY\u0001\u0000\u0000"+
		"\u0000[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\]\u0001\u0000"+
		"\u0000\u0000]\u0007\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000"+
		"_a\u0005\u0002\u0000\u0000`b\u00036\u001b\u0000a`\u0001\u0000\u0000\u0000"+
		"ab\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000cd\u0005E\u0000\u0000"+
		"d\t\u0001\u0000\u0000\u0000ei\u0005\u0006\u0000\u0000fi\u0005\n\u0000"+
		"\u0000gi\u0003\u001a\r\u0000he\u0001\u0000\u0000\u0000hf\u0001\u0000\u0000"+
		"\u0000hg\u0001\u0000\u0000\u0000i\u000b\u0001\u0000\u0000\u0000jk\u0003"+
		"\u000e\u0007\u0000kl\u0003\u0016\u000b\u0000lm\u0003\u0010\b\u0000mq\u0001"+
		"\u0000\u0000\u0000nq\u0003\u0012\t\u0000oq\u0003\u0014\n\u0000pj\u0001"+
		"\u0000\u0000\u0000pn\u0001\u0000\u0000\u0000po\u0001\u0000\u0000\u0000"+
		"q\r\u0001\u0000\u0000\u0000rs\u0005\u0005\u0000\u0000sw\u0005\u0018\u0000"+
		"\u0000tv\u0003\u0018\f\u0000ut\u0001\u0000\u0000\u0000vy\u0001\u0000\u0000"+
		"\u0000wu\u0001\u0000\u0000\u0000wx\u0001\u0000\u0000\u0000xz\u0001\u0000"+
		"\u0000\u0000yw\u0001\u0000\u0000\u0000z{\u0005\u0014\u0000\u0000{\u000f"+
		"\u0001\u0000\u0000\u0000|}\u0005\u0005\u0000\u0000}~\u0005\u0015\u0000"+
		"\u0000~\u007f\u0005\u0018\u0000\u0000\u007f\u0080\u0005\u0014\u0000\u0000"+
		"\u0080\u0011\u0001\u0000\u0000\u0000\u0081\u0082\u0005\u0005\u0000\u0000"+
		"\u0082\u0086\u0005\u0018\u0000\u0000\u0083\u0085\u0003\u0018\f\u0000\u0084"+
		"\u0083\u0001\u0000\u0000\u0000\u0085\u0088\u0001\u0000\u0000\u0000\u0086"+
		"\u0084\u0001\u0000\u0000\u0000\u0086\u0087\u0001\u0000\u0000\u0000\u0087"+
		"\u0089\u0001\u0000\u0000\u0000\u0088\u0086\u0001\u0000\u0000\u0000\u0089"+
		"\u008a\u0005\u0015\u0000\u0000\u008a\u008b\u0005\u0014\u0000\u0000\u008b"+
		"\u0013\u0001\u0000\u0000\u0000\u008c\u008d\u0005\u0005\u0000\u0000\u008d"+
		"\u0091\u0005\u0018\u0000\u0000\u008e\u0090\u0003\u0018\f\u0000\u008f\u008e"+
		"\u0001\u0000\u0000\u0000\u0090\u0093\u0001\u0000\u0000\u0000\u0091\u008f"+
		"\u0001\u0000\u0000\u0000\u0091\u0092\u0001\u0000\u0000\u0000\u0092\u0094"+
		"\u0001\u0000\u0000\u0000\u0093\u0091\u0001\u0000\u0000\u0000\u0094\u0095"+
		"\u0005\u0014\u0000\u0000\u0095\u0015\u0001\u0000\u0000\u0000\u0096\u009a"+
		"\u0003\f\u0006\u0000\u0097\u009a\u0003\n\u0005\u0000\u0098\u009a\u0005"+
		"\u0007\u0000\u0000\u0099\u0096\u0001\u0000\u0000\u0000\u0099\u0097\u0001"+
		"\u0000\u0000\u0000\u0099\u0098\u0001\u0000\u0000\u0000\u009a\u009d\u0001"+
		"\u0000\u0000\u0000\u009b\u0099\u0001\u0000\u0000\u0000\u009b\u009c\u0001"+
		"\u0000\u0000\u0000\u009c\u0017\u0001\u0000\u0000\u0000\u009d\u009b\u0001"+
		"\u0000\u0000\u0000\u009e\u009f\u0005\u0018\u0000\u0000\u009f\u00a0\u0005"+
		"\u0016\u0000\u0000\u00a0\u00a3\u0005\u0017\u0000\u0000\u00a1\u00a3\u0005"+
		"\u0018\u0000\u0000\u00a2\u009e\u0001\u0000\u0000\u0000\u00a2\u00a1\u0001"+
		"\u0000\u0000\u0000\u00a3\u0019\u0001\u0000\u0000\u0000\u00a4\u00aa\u0003"+
		"\u001c\u000e\u0000\u00a5\u00aa\u0003\u001e\u000f\u0000\u00a6\u00aa\u0003"+
		" \u0010\u0000\u00a7\u00aa\u0003\"\u0011\u0000\u00a8\u00aa\u0005\u0013"+
		"\u0000\u0000\u00a9\u00a4\u0001\u0000\u0000\u0000\u00a9\u00a5\u0001\u0000"+
		"\u0000\u0000\u00a9\u00a6\u0001\u0000\u0000\u0000\u00a9\u00a7\u0001\u0000"+
		"\u0000\u0000\u00a9\u00a8\u0001\u0000\u0000\u0000\u00aa\u001b\u0001\u0000"+
		"\u0000\u0000\u00ab\u00ac\u0005\u000b\u0000\u0000\u00ac\u00ad\u0003\u0016"+
		"\u000b\u0000\u00ad\u00ae\u0005\r\u0000\u0000\u00ae\u001d\u0001\u0000\u0000"+
		"\u0000\u00af\u00b0\u0005\u000e\u0000\u0000\u00b0\u00b3\u0003\u0016\u000b"+
		"\u0000\u00b1\u00b2\u0005\f\u0000\u0000\u00b2\u00b4\u0003\u0016\u000b\u0000"+
		"\u00b3\u00b1\u0001\u0000\u0000\u0000\u00b3\u00b4\u0001\u0000\u0000\u0000"+
		"\u00b4\u00b5\u0001\u0000\u0000\u0000\u00b5\u00b6\u0005\u000f\u0000\u0000"+
		"\u00b6\u001f\u0001\u0000\u0000\u0000\u00b7\u00b8\u0005\u0010\u0000\u0000"+
		"\u00b8\u00b9\u0003\u0016\u000b\u0000\u00b9\u00ba\u0005\u0011\u0000\u0000"+
		"\u00ba!\u0001\u0000\u0000\u0000\u00bb\u00bc\u0005\u0012\u0000\u0000\u00bc"+
		"#\u0001\u0000\u0000\u0000\u00bd\u00bf\u0003&\u0013\u0000\u00be\u00bd\u0001"+
		"\u0000\u0000\u0000\u00bf\u00c0\u0001\u0000\u0000\u0000\u00c0\u00be\u0001"+
		"\u0000\u0000\u0000\u00c0\u00c1\u0001\u0000\u0000\u0000\u00c1%\u0001\u0000"+
		"\u0000\u0000\u00c2\u00c3\u0003(\u0014\u0000\u00c3\u00c7\u0005.\u0000\u0000"+
		"\u00c4\u00c6\u00030\u0018\u0000\u00c5\u00c4\u0001\u0000\u0000\u0000\u00c6"+
		"\u00c9\u0001\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000\u0000\u00c7"+
		"\u00c8\u0001\u0000\u0000\u0000\u00c8\u00ca\u0001\u0000\u0000\u0000\u00c9"+
		"\u00c7\u0001\u0000\u0000\u0000\u00ca\u00cb\u0005/\u0000\u0000\u00cb\'"+
		"\u0001\u0000\u0000\u0000\u00cc\u00d0\u0003*\u0015\u0000\u00cd\u00cf\u0003"+
		"*\u0015\u0000\u00ce\u00cd\u0001\u0000\u0000\u0000\u00cf\u00d2\u0001\u0000"+
		"\u0000\u0000\u00d0\u00ce\u0001\u0000\u0000\u0000\u00d0\u00d1\u0001\u0000"+
		"\u0000\u0000\u00d1)\u0001\u0000\u0000\u0000\u00d2\u00d0\u0001\u0000\u0000"+
		"\u0000\u00d3\u00d5\u0003,\u0016\u0000\u00d4\u00d6\u0003.\u0017\u0000\u00d5"+
		"\u00d4\u0001\u0000\u0000\u0000\u00d5\u00d6\u0001\u0000\u0000\u0000\u00d6"+
		"+\u0001\u0000\u0000\u0000\u00d7\u00d8\u0007\u0000\u0000\u0000\u00d8-\u0001"+
		"\u0000\u0000\u0000\u00d9\u00da\u00050\u0000\u0000\u00da\u00db\u00055\u0000"+
		"\u0000\u00db/\u0001\u0000\u0000\u0000\u00dc\u00dd\u00034\u001a\u0000\u00dd"+
		"\u00de\u00050\u0000\u0000\u00de\u00df\u00032\u0019\u0000\u00df\u00e0\u0005"+
		"1\u0000\u0000\u00e01\u0001\u0000\u0000\u0000\u00e1\u00e3\u0007\u0001\u0000"+
		"\u0000\u00e2\u00e1\u0001\u0000\u0000\u0000\u00e3\u00e4\u0001\u0000\u0000"+
		"\u0000\u00e4\u00e2\u0001\u0000\u0000\u0000\u00e4\u00e5\u0001\u0000\u0000"+
		"\u0000\u00e53\u0001\u0000\u0000\u0000\u00e6\u00e7\u0007\u0002\u0000\u0000"+
		"\u00e75\u0001\u0000\u0000\u0000\u00e8\u00eb\u0003:\u001d\u0000\u00e9\u00eb"+
		"\u0003>\u001f\u0000\u00ea\u00e8\u0001\u0000\u0000\u0000\u00ea\u00e9\u0001"+
		"\u0000\u0000\u0000\u00eb7\u0001\u0000\u0000\u0000\u00ec\u00f5\u0003>\u001f"+
		"\u0000\u00ed\u00f5\u0005F\u0000\u0000\u00ee\u00f5\u0005G\u0000\u0000\u00ef"+
		"\u00f5\u0005B\u0000\u0000\u00f0\u00f5\u0003:\u001d\u0000\u00f1\u00f5\u0005"+
		"?\u0000\u0000\u00f2\u00f5\u0005@\u0000\u0000\u00f3\u00f5\u0005A\u0000"+
		"\u0000\u00f4\u00ec\u0001\u0000\u0000\u0000\u00f4\u00ed\u0001\u0000\u0000"+
		"\u0000\u00f4\u00ee\u0001\u0000\u0000\u0000\u00f4\u00ef\u0001\u0000\u0000"+
		"\u0000\u00f4\u00f0\u0001\u0000\u0000\u0000\u00f4\u00f1\u0001\u0000\u0000"+
		"\u0000\u00f4\u00f2\u0001\u0000\u0000\u0000\u00f4\u00f3\u0001\u0000\u0000"+
		"\u0000\u00f59\u0001\u0000\u0000\u0000\u00f6\u00ff\u00059\u0000\u0000\u00f7"+
		"\u00fc\u0003<\u001e\u0000\u00f8\u00f9\u0005>\u0000\u0000\u00f9\u00fb\u0003"+
		"<\u001e\u0000\u00fa\u00f8\u0001\u0000\u0000\u0000\u00fb\u00fe\u0001\u0000"+
		"\u0000\u0000\u00fc\u00fa\u0001\u0000\u0000\u0000\u00fc\u00fd\u0001\u0000"+
		"\u0000\u0000\u00fd\u0100\u0001\u0000\u0000\u0000\u00fe\u00fc\u0001\u0000"+
		"\u0000\u0000\u00ff\u00f7\u0001\u0000\u0000\u0000\u00ff\u0100\u0001\u0000"+
		"\u0000\u0000\u0100\u0101\u0001\u0000\u0000\u0000\u0101\u0105\u0005:\u0000"+
		"\u0000\u0102\u0103\u00059\u0000\u0000\u0103\u0105\u0005:\u0000\u0000\u0104"+
		"\u00f6\u0001\u0000\u0000\u0000\u0104\u0102\u0001\u0000\u0000\u0000\u0105"+
		";\u0001\u0000\u0000\u0000\u0106\u0107\u0005B\u0000\u0000\u0107\u0108\u0005"+
		"=\u0000\u0000\u0108\u0109\u00038\u001c\u0000\u0109=\u0001\u0000\u0000"+
		"\u0000\u010a\u0113\u0005;\u0000\u0000\u010b\u0110\u00038\u001c\u0000\u010c"+
		"\u010d\u0005>\u0000\u0000\u010d\u010f\u00038\u001c\u0000\u010e\u010c\u0001"+
		"\u0000\u0000\u0000\u010f\u0112\u0001\u0000\u0000\u0000\u0110\u010e\u0001"+
		"\u0000\u0000\u0000\u0110\u0111\u0001\u0000\u0000\u0000\u0111\u0114\u0001"+
		"\u0000\u0000\u0000\u0112\u0110\u0001\u0000\u0000\u0000\u0113\u010b\u0001"+
		"\u0000\u0000\u0000\u0113\u0114\u0001\u0000\u0000\u0000\u0114\u0115\u0001"+
		"\u0000\u0000\u0000\u0115\u0119\u0005<\u0000\u0000\u0116\u0117\u0005;\u0000"+
		"\u0000\u0117\u0119\u0005<\u0000\u0000\u0118\u010a\u0001\u0000\u0000\u0000"+
		"\u0118\u0116\u0001\u0000\u0000\u0000\u0119?\u0001\u0000\u0000\u0000\u001e"+
		"EGOQW\\ahpw\u0086\u0091\u0099\u009b\u00a2\u00a9\u00b3\u00c0\u00c7\u00d0"+
		"\u00d5\u00e4\u00ea\u00f4\u00fc\u00ff\u0104\u0110\u0113\u0118";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}