// Generated from Simple.g4 by ANTLR 4.4
package com.test.interpretete;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast"})
public class SimpleLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.4", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		WS=1, PROGRAM=2, VAR=3, PRINTLN=4, PLUS=5, MINUS=6, MULT=7, DIV=8, AND=9, 
		OR=10, NOT=11, GT=12, LT=13, GEQ=14, LEQ=15, EQ=16, NEQ=17, ASSIGN=18, 
		BRACKET_OPEN=19, BRACKET_CLOSE=20, PAR_OPEN=21, PAR_CLOSE=22, SEMICOLON=23, 
		ID=24, NUMBER=25;
	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	public static final String[] tokenNames = {
		"'\\u0000'", "'\\u0001'", "'\\u0002'", "'\\u0003'", "'\\u0004'", "'\\u0005'", 
		"'\\u0006'", "'\\u0007'", "'\b'", "'\t'", "'\n'", "'\\u000B'", "'\f'", 
		"'\r'", "'\\u000E'", "'\\u000F'", "'\\u0010'", "'\\u0011'", "'\\u0012'", 
		"'\\u0013'", "'\\u0014'", "'\\u0015'", "'\\u0016'", "'\\u0017'", "'\\u0018'", 
		"'\\u0019'"
	};
	public static final String[] ruleNames = {
		"WS", "PROGRAM", "VAR", "PRINTLN", "PLUS", "MINUS", "MULT", "DIV", "AND", 
		"OR", "NOT", "GT", "LT", "GEQ", "LEQ", "EQ", "NEQ", "ASSIGN", "BRACKET_OPEN", 
		"BRACKET_CLOSE", "PAR_OPEN", "PAR_CLOSE", "SEMICOLON", "ID", "NUMBER"
	};


	public SimpleLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Simple.g4"; }

	@Override
	public String[] getTokenNames() { return tokenNames; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\3\u0430\ud6d1\u8206\uad2d\u4417\uaef1\u8d80\uaadd\2\33\u0084\b\1\4\2"+
		"\t\2\4\3\t\3\4\4\t\4\4\5\t\5\4\6\t\6\4\7\t\7\4\b\t\b\4\t\t\t\4\n\t\n\4"+
		"\13\t\13\4\f\t\f\4\r\t\r\4\16\t\16\4\17\t\17\4\20\t\20\4\21\t\21\4\22"+
		"\t\22\4\23\t\23\4\24\t\24\4\25\t\25\4\26\t\26\4\27\t\27\4\30\t\30\4\31"+
		"\t\31\4\32\t\32\3\2\6\2\67\n\2\r\2\16\28\3\2\3\2\3\3\3\3\3\3\3\3\3\3\3"+
		"\3\3\3\3\3\3\4\3\4\3\4\3\4\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\5\3\6\3\6\3\7"+
		"\3\7\3\b\3\b\3\t\3\t\3\n\3\13\3\f\3\r\3\r\3\16\3\16\3\17\3\17\3\17\3\17"+
		"\3\20\3\20\3\20\3\21\3\21\3\21\3\22\3\22\3\22\3\23\3\23\3\24\3\24\3\25"+
		"\3\25\3\26\3\26\3\27\3\27\3\30\3\30\3\31\3\31\7\31{\n\31\f\31\16\31~\13"+
		"\31\3\32\6\32\u0081\n\32\r\32\16\32\u0082\2\2\33\3\3\5\4\7\5\t\6\13\7"+
		"\r\b\17\t\21\n\23\13\25\f\27\r\31\16\33\17\35\20\37\21!\22#\23%\24\'\25"+
		")\26+\27-\30/\31\61\32\63\33\3\2\6\5\2\13\f\17\17\"\"\5\2C\\aac|\6\2\62"+
		";C\\aac|\3\2\62;\u0083\2\3\3\2\2\2\2\5\3\2\2\2\2\7\3\2\2\2\2\t\3\2\2\2"+
		"\2\13\3\2\2\2\2\r\3\2\2\2\2\17\3\2\2\2\2\21\3\2\2\2\2\23\3\2\2\2\2\25"+
		"\3\2\2\2\2\27\3\2\2\2\2\31\3\2\2\2\2\33\3\2\2\2\2\35\3\2\2\2\2\37\3\2"+
		"\2\2\2!\3\2\2\2\2#\3\2\2\2\2%\3\2\2\2\2\'\3\2\2\2\2)\3\2\2\2\2+\3\2\2"+
		"\2\2-\3\2\2\2\2/\3\2\2\2\2\61\3\2\2\2\2\63\3\2\2\2\3\66\3\2\2\2\5<\3\2"+
		"\2\2\7D\3\2\2\2\tH\3\2\2\2\13P\3\2\2\2\rR\3\2\2\2\17T\3\2\2\2\21V\3\2"+
		"\2\2\23X\3\2\2\2\25Y\3\2\2\2\27Z\3\2\2\2\31[\3\2\2\2\33]\3\2\2\2\35_\3"+
		"\2\2\2\37c\3\2\2\2!f\3\2\2\2#i\3\2\2\2%l\3\2\2\2\'n\3\2\2\2)p\3\2\2\2"+
		"+r\3\2\2\2-t\3\2\2\2/v\3\2\2\2\61x\3\2\2\2\63\u0080\3\2\2\2\65\67\t\2"+
		"\2\2\66\65\3\2\2\2\678\3\2\2\28\66\3\2\2\289\3\2\2\29:\3\2\2\2:;\b\2\2"+
		"\2;\4\3\2\2\2<=\7r\2\2=>\7t\2\2>?\7q\2\2?@\7i\2\2@A\7t\2\2AB\7c\2\2BC"+
		"\7o\2\2C\6\3\2\2\2DE\7x\2\2EF\7c\2\2FG\7t\2\2G\b\3\2\2\2HI\7r\2\2IJ\7"+
		"t\2\2JK\7k\2\2KL\7p\2\2LM\7v\2\2MN\7n\2\2NO\7p\2\2O\n\3\2\2\2PQ\7-\2\2"+
		"Q\f\3\2\2\2RS\7/\2\2S\16\3\2\2\2TU\7,\2\2U\20\3\2\2\2VW\7\61\2\2W\22\3"+
		"\2\2\2[\\\7@\2\2\\\32\3\2\2\2]^\7>\2\2^\34\3\2\2\2_`\7@\2\2`a\7?\2\2a"+
		"b\7?\2\2b\36\3\2\2\2cd\7>\2\2de\7?\2\2e \3\2\2\2fg\7?\2\2gh\7?\2\2h\""+
		"\3\2\2\2ij\7#\2\2jk\7-\2\2k$\3\2\2\2lm\7?\2\2m&\3\2\2\2no\7}\2\2o(\3\2"+
		"\2\2pq\7\177\2\2q*\3\2\2\2rs\7*\2\2s,\3\2\2\2tu\7+\2\2u.\3\2\2\2vw\7="+
		"\2\2w\60\3\2\2\2x|\t\3\2\2y{\t\4\2\2zy\3\2\2\2{~\3\2\2\2|z\3\2\2\2|}\3"+
		"\2\2\2}\62\3\2\2\2~|\3\2\2\2\177\u0081\t\5\2\2\u0080\177\3\2\2\2\u0081"+
		"\u0082\3\2\2\2\u0082\u0080\3\2\2\2\u0082\u0083\3\2\2\2\u0083\64\3\2\2"+
		"\2\6\28|\u0082\3\b\2\2";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}