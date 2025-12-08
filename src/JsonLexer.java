// Generated from C:/Users/hp/IdeaProjects/Json/src/JsonLexer.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class JsonLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		LBRACE=1, RBRACE=2, LBRACKET=3, RBRACKET=4, COLON=5, COMMA=6, TRUE=7, 
		FALSE=8, NULL=9, STRING=10, NUMBER=11, WS=12;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"LBRACE", "RBRACE", "LBRACKET", "RBRACKET", "COLON", "COMMA", "TRUE", 
			"FALSE", "NULL", "STRING", "NUMBER", "INT", "EXP", "ESC", "HEX", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'{'", "'}'", "'['", "']'", "':'", "','", "'true'", "'false'", 
			"'null'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "LBRACE", "RBRACE", "LBRACKET", "RBRACKET", "COLON", "COMMA", "TRUE", 
			"FALSE", "NULL", "STRING", "NUMBER", "WS"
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


	public JsonLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "JsonLexer.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\f|\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t"+
		"\u0005\tA\b\t\n\t\f\tD\t\t\u0001\t\u0001\t\u0001\n\u0003\nI\b\n\u0001"+
		"\n\u0001\n\u0001\n\u0004\nN\b\n\u000b\n\f\nO\u0003\nR\b\n\u0001\n\u0003"+
		"\nU\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000bZ\b\u000b\n\u000b"+
		"\f\u000b]\t\u000b\u0003\u000b_\b\u000b\u0001\f\u0001\f\u0003\fc\b\f\u0001"+
		"\f\u0004\ff\b\f\u000b\f\f\fg\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0003\rr\b\r\u0001\u000e\u0001\u000e\u0001\u000f\u0004"+
		"\u000fw\b\u000f\u000b\u000f\f\u000fx\u0001\u000f\u0001\u000f\u0000\u0000"+
		"\u0010\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006"+
		"\r\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\u0000\u0019\u0000\u001b"+
		"\u0000\u001d\u0000\u001f\f\u0001\u0000\b\u0002\u0000\"\"\\\\\u0001\u0000"+
		"09\u0001\u000019\u0002\u0000EEee\u0002\u0000++--\b\u0000\"\"//\\\\bbf"+
		"fnnrrtt\u0003\u000009AFaf\u0003\u0000\t\n\r\r  \u0083\u0000\u0001\u0001"+
		"\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001"+
		"\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000"+
		"\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000"+
		"\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000"+
		"\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000"+
		"\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0001!\u0001\u0000\u0000\u0000"+
		"\u0003#\u0001\u0000\u0000\u0000\u0005%\u0001\u0000\u0000\u0000\u0007\'"+
		"\u0001\u0000\u0000\u0000\t)\u0001\u0000\u0000\u0000\u000b+\u0001\u0000"+
		"\u0000\u0000\r-\u0001\u0000\u0000\u0000\u000f2\u0001\u0000\u0000\u0000"+
		"\u00118\u0001\u0000\u0000\u0000\u0013=\u0001\u0000\u0000\u0000\u0015H"+
		"\u0001\u0000\u0000\u0000\u0017^\u0001\u0000\u0000\u0000\u0019`\u0001\u0000"+
		"\u0000\u0000\u001bi\u0001\u0000\u0000\u0000\u001ds\u0001\u0000\u0000\u0000"+
		"\u001fv\u0001\u0000\u0000\u0000!\"\u0005{\u0000\u0000\"\u0002\u0001\u0000"+
		"\u0000\u0000#$\u0005}\u0000\u0000$\u0004\u0001\u0000\u0000\u0000%&\u0005"+
		"[\u0000\u0000&\u0006\u0001\u0000\u0000\u0000\'(\u0005]\u0000\u0000(\b"+
		"\u0001\u0000\u0000\u0000)*\u0005:\u0000\u0000*\n\u0001\u0000\u0000\u0000"+
		"+,\u0005,\u0000\u0000,\f\u0001\u0000\u0000\u0000-.\u0005t\u0000\u0000"+
		"./\u0005r\u0000\u0000/0\u0005u\u0000\u000001\u0005e\u0000\u00001\u000e"+
		"\u0001\u0000\u0000\u000023\u0005f\u0000\u000034\u0005a\u0000\u000045\u0005"+
		"l\u0000\u000056\u0005s\u0000\u000067\u0005e\u0000\u00007\u0010\u0001\u0000"+
		"\u0000\u000089\u0005n\u0000\u00009:\u0005u\u0000\u0000:;\u0005l\u0000"+
		"\u0000;<\u0005l\u0000\u0000<\u0012\u0001\u0000\u0000\u0000=B\u0005\"\u0000"+
		"\u0000>A\u0003\u001b\r\u0000?A\b\u0000\u0000\u0000@>\u0001\u0000\u0000"+
		"\u0000@?\u0001\u0000\u0000\u0000AD\u0001\u0000\u0000\u0000B@\u0001\u0000"+
		"\u0000\u0000BC\u0001\u0000\u0000\u0000CE\u0001\u0000\u0000\u0000DB\u0001"+
		"\u0000\u0000\u0000EF\u0005\"\u0000\u0000F\u0014\u0001\u0000\u0000\u0000"+
		"GI\u0005-\u0000\u0000HG\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000"+
		"IJ\u0001\u0000\u0000\u0000JQ\u0003\u0017\u000b\u0000KM\u0005.\u0000\u0000"+
		"LN\u0007\u0001\u0000\u0000ML\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000"+
		"\u0000OM\u0001\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000PR\u0001\u0000"+
		"\u0000\u0000QK\u0001\u0000\u0000\u0000QR\u0001\u0000\u0000\u0000RT\u0001"+
		"\u0000\u0000\u0000SU\u0003\u0019\f\u0000TS\u0001\u0000\u0000\u0000TU\u0001"+
		"\u0000\u0000\u0000U\u0016\u0001\u0000\u0000\u0000V_\u00050\u0000\u0000"+
		"W[\u0007\u0002\u0000\u0000XZ\u0007\u0001\u0000\u0000YX\u0001\u0000\u0000"+
		"\u0000Z]\u0001\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000[\\\u0001\u0000"+
		"\u0000\u0000\\_\u0001\u0000\u0000\u0000][\u0001\u0000\u0000\u0000^V\u0001"+
		"\u0000\u0000\u0000^W\u0001\u0000\u0000\u0000_\u0018\u0001\u0000\u0000"+
		"\u0000`b\u0007\u0003\u0000\u0000ac\u0007\u0004\u0000\u0000ba\u0001\u0000"+
		"\u0000\u0000bc\u0001\u0000\u0000\u0000ce\u0001\u0000\u0000\u0000df\u0007"+
		"\u0001\u0000\u0000ed\u0001\u0000\u0000\u0000fg\u0001\u0000\u0000\u0000"+
		"ge\u0001\u0000\u0000\u0000gh\u0001\u0000\u0000\u0000h\u001a\u0001\u0000"+
		"\u0000\u0000iq\u0005\\\u0000\u0000jr\u0007\u0005\u0000\u0000kl\u0005u"+
		"\u0000\u0000lm\u0003\u001d\u000e\u0000mn\u0003\u001d\u000e\u0000no\u0003"+
		"\u001d\u000e\u0000op\u0003\u001d\u000e\u0000pr\u0001\u0000\u0000\u0000"+
		"qj\u0001\u0000\u0000\u0000qk\u0001\u0000\u0000\u0000r\u001c\u0001\u0000"+
		"\u0000\u0000st\u0007\u0006\u0000\u0000t\u001e\u0001\u0000\u0000\u0000"+
		"uw\u0007\u0007\u0000\u0000vu\u0001\u0000\u0000\u0000wx\u0001\u0000\u0000"+
		"\u0000xv\u0001\u0000\u0000\u0000xy\u0001\u0000\u0000\u0000yz\u0001\u0000"+
		"\u0000\u0000z{\u0006\u000f\u0000\u0000{ \u0001\u0000\u0000\u0000\r\u0000"+
		"@BHOQT[^bgqx\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}