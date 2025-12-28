// Generated from HugoSpring.g4 by ANTLR 4.13.2
package be.kdg.java.hugoSpring.parser.generated;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class HugoSpringParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		MODEL=1, IF=2, FOR=3, IN=4, ELSE=5, VAR_REF=6, LPAREN=7, RPAREN=8, LBRACE=9, 
		RBRACE=10, DOT=11, ID=12, WS=13, OTHER=14;
	public static final int
		RULE_template = 0, RULE_expr = 1, RULE_ifStatement = 2, RULE_forStatement = 3, 
		RULE_text = 4;
	private static String[] makeRuleNames() {
		return new String[] {
			"template", "expr", "ifStatement", "forStatement", "text"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'@model'", "'@if'", "'@for'", "'in'", "'@else'", null, "'('", 
			"')'", "'{'", "'}'", "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "MODEL", "IF", "FOR", "IN", "ELSE", "VAR_REF", "LPAREN", "RPAREN", 
			"LBRACE", "RBRACE", "DOT", "ID", "WS", "OTHER"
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
	public String getGrammarFileName() { return "HugoSpring.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public HugoSpringParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<IfStatementContext> ifStatement() {
			return getRuleContexts(IfStatementContext.class);
		}
		public IfStatementContext ifStatement(int i) {
			return getRuleContext(IfStatementContext.class,i);
		}
		public List<ForStatementContext> forStatement() {
			return getRuleContexts(ForStatementContext.class);
		}
		public ForStatementContext forStatement(int i) {
			return getRuleContext(ForStatementContext.class,i);
		}
		public List<TextContext> text() {
			return getRuleContexts(TextContext.class);
		}
		public TextContext text(int i) {
			return getRuleContext(TextContext.class,i);
		}
		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_template; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HugoSpringVisitor ) return ((HugoSpringVisitor<? extends T>)visitor).visitTemplate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_template);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(16);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(14);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case MODEL:
					case VAR_REF:
						{
						setState(10);
						expr();
						}
						break;
					case IF:
						{
						setState(11);
						ifStatement();
						}
						break;
					case FOR:
						{
						setState(12);
						forStatement();
						}
						break;
					case LPAREN:
					case RPAREN:
					case LBRACE:
					case RBRACE:
					case DOT:
					case ID:
					case WS:
					case OTHER:
						{
						setState(13);
						text();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(18);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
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
	public static class ExprContext extends ParserRuleContext {
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
	 
		public ExprContext() { }
		public void copyFrom(ExprContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ModelPropertyContext extends ExprContext {
		public TerminalNode DOT() { return getToken(HugoSpringParser.DOT, 0); }
		public TerminalNode ID() { return getToken(HugoSpringParser.ID, 0); }
		public TerminalNode MODEL() { return getToken(HugoSpringParser.MODEL, 0); }
		public TerminalNode VAR_REF() { return getToken(HugoSpringParser.VAR_REF, 0); }
		public ModelPropertyContext(ExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).enterModelProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).exitModelProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HugoSpringVisitor ) return ((HugoSpringVisitor<? extends T>)visitor).visitModelProperty(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ModelBaseContext extends ExprContext {
		public TerminalNode MODEL() { return getToken(HugoSpringParser.MODEL, 0); }
		public TerminalNode VAR_REF() { return getToken(HugoSpringParser.VAR_REF, 0); }
		public ModelBaseContext(ExprContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).enterModelBase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).exitModelBase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HugoSpringVisitor ) return ((HugoSpringVisitor<? extends T>)visitor).visitModelBase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		ExprContext _localctx = new ExprContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_expr);
		int _la;
		try {
			setState(23);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				_localctx = new ModelPropertyContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(19);
				_la = _input.LA(1);
				if ( !(_la==MODEL || _la==VAR_REF) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(20);
				match(DOT);
				setState(21);
				match(ID);
				}
				break;
			case 2:
				_localctx = new ModelBaseContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(22);
				_la = _input.LA(1);
				if ( !(_la==MODEL || _la==VAR_REF) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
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
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(HugoSpringParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(HugoSpringParser.LPAREN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(HugoSpringParser.RPAREN, 0); }
		public List<TerminalNode> LBRACE() { return getTokens(HugoSpringParser.LBRACE); }
		public TerminalNode LBRACE(int i) {
			return getToken(HugoSpringParser.LBRACE, i);
		}
		public List<TemplateContext> template() {
			return getRuleContexts(TemplateContext.class);
		}
		public TemplateContext template(int i) {
			return getRuleContext(TemplateContext.class,i);
		}
		public List<TerminalNode> RBRACE() { return getTokens(HugoSpringParser.RBRACE); }
		public TerminalNode RBRACE(int i) {
			return getToken(HugoSpringParser.RBRACE, i);
		}
		public List<TerminalNode> WS() { return getTokens(HugoSpringParser.WS); }
		public TerminalNode WS(int i) {
			return getToken(HugoSpringParser.WS, i);
		}
		public TerminalNode ELSE() { return getToken(HugoSpringParser.ELSE, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).enterIfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).exitIfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HugoSpringVisitor ) return ((HugoSpringVisitor<? extends T>)visitor).visitIfStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_ifStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(25);
			match(IF);
			setState(27);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(26);
				match(WS);
				}
			}

			setState(29);
			match(LPAREN);
			setState(31);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(30);
				match(WS);
				}
			}

			setState(33);
			expr();
			setState(35);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(34);
				match(WS);
				}
			}

			setState(37);
			match(RPAREN);
			setState(39);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(38);
				match(WS);
				}
			}

			setState(41);
			match(LBRACE);
			setState(42);
			template();
			setState(43);
			match(RBRACE);
			setState(55);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				{
				setState(45);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(44);
					match(WS);
					}
				}

				setState(47);
				match(ELSE);
				setState(49);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==WS) {
					{
					setState(48);
					match(WS);
					}
				}

				setState(51);
				match(LBRACE);
				setState(52);
				template();
				setState(53);
				match(RBRACE);
				}
				break;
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
	public static class ForStatementContext extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(HugoSpringParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(HugoSpringParser.LPAREN, 0); }
		public TerminalNode ID() { return getToken(HugoSpringParser.ID, 0); }
		public TerminalNode IN() { return getToken(HugoSpringParser.IN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(HugoSpringParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(HugoSpringParser.LBRACE, 0); }
		public TemplateContext template() {
			return getRuleContext(TemplateContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(HugoSpringParser.RBRACE, 0); }
		public List<TerminalNode> WS() { return getTokens(HugoSpringParser.WS); }
		public TerminalNode WS(int i) {
			return getToken(HugoSpringParser.WS, i);
		}
		public ForStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).enterForStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).exitForStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HugoSpringVisitor ) return ((HugoSpringVisitor<? extends T>)visitor).visitForStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForStatementContext forStatement() throws RecognitionException {
		ForStatementContext _localctx = new ForStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_forStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(57);
			match(FOR);
			setState(59);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(58);
				match(WS);
				}
			}

			setState(61);
			match(LPAREN);
			setState(63);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(62);
				match(WS);
				}
			}

			setState(65);
			match(ID);
			setState(67); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(66);
				match(WS);
				}
				}
				setState(69); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==WS );
			setState(71);
			match(IN);
			setState(73); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(72);
				match(WS);
				}
				}
				setState(75); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==WS );
			setState(77);
			expr();
			setState(79);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(78);
				match(WS);
				}
			}

			setState(81);
			match(RPAREN);
			setState(83);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WS) {
				{
				setState(82);
				match(WS);
				}
			}

			setState(85);
			match(LBRACE);
			setState(86);
			template();
			setState(87);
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
	public static class TextContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(HugoSpringParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(HugoSpringParser.ID, i);
		}
		public List<TerminalNode> WS() { return getTokens(HugoSpringParser.WS); }
		public TerminalNode WS(int i) {
			return getToken(HugoSpringParser.WS, i);
		}
		public List<TerminalNode> OTHER() { return getTokens(HugoSpringParser.OTHER); }
		public TerminalNode OTHER(int i) {
			return getToken(HugoSpringParser.OTHER, i);
		}
		public List<TerminalNode> DOT() { return getTokens(HugoSpringParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(HugoSpringParser.DOT, i);
		}
		public List<TerminalNode> LPAREN() { return getTokens(HugoSpringParser.LPAREN); }
		public TerminalNode LPAREN(int i) {
			return getToken(HugoSpringParser.LPAREN, i);
		}
		public List<TerminalNode> RPAREN() { return getTokens(HugoSpringParser.RPAREN); }
		public TerminalNode RPAREN(int i) {
			return getToken(HugoSpringParser.RPAREN, i);
		}
		public List<TerminalNode> LBRACE() { return getTokens(HugoSpringParser.LBRACE); }
		public TerminalNode LBRACE(int i) {
			return getToken(HugoSpringParser.LBRACE, i);
		}
		public List<TerminalNode> RBRACE() { return getTokens(HugoSpringParser.RBRACE); }
		public TerminalNode RBRACE(int i) {
			return getToken(HugoSpringParser.RBRACE, i);
		}
		public TextContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_text; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).enterText(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HugoSpringListener ) ((HugoSpringListener)listener).exitText(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HugoSpringVisitor ) return ((HugoSpringVisitor<? extends T>)visitor).visitText(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TextContext text() throws RecognitionException {
		TextContext _localctx = new TextContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_text);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(90); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(89);
					_la = _input.LA(1);
					if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 32640L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(92); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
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

	public static final String _serializedATN =
		"\u0004\u0001\u000e_\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u000f\b\u0000\n"+
		"\u0000\f\u0000\u0012\t\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0003\u0001\u0018\b\u0001\u0001\u0002\u0001\u0002\u0003\u0002\u001c"+
		"\b\u0002\u0001\u0002\u0001\u0002\u0003\u0002 \b\u0002\u0001\u0002\u0001"+
		"\u0002\u0003\u0002$\b\u0002\u0001\u0002\u0001\u0002\u0003\u0002(\b\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002.\b\u0002"+
		"\u0001\u0002\u0001\u0002\u0003\u00022\b\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0003\u00028\b\u0002\u0001\u0003\u0001\u0003"+
		"\u0003\u0003<\b\u0003\u0001\u0003\u0001\u0003\u0003\u0003@\b\u0003\u0001"+
		"\u0003\u0001\u0003\u0004\u0003D\b\u0003\u000b\u0003\f\u0003E\u0001\u0003"+
		"\u0001\u0003\u0004\u0003J\b\u0003\u000b\u0003\f\u0003K\u0001\u0003\u0001"+
		"\u0003\u0003\u0003P\b\u0003\u0001\u0003\u0001\u0003\u0003\u0003T\b\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0004\u0004"+
		"[\b\u0004\u000b\u0004\f\u0004\\\u0001\u0004\u0000\u0000\u0005\u0000\u0002"+
		"\u0004\u0006\b\u0000\u0002\u0002\u0000\u0001\u0001\u0006\u0006\u0001\u0000"+
		"\u0007\u000el\u0000\u0010\u0001\u0000\u0000\u0000\u0002\u0017\u0001\u0000"+
		"\u0000\u0000\u0004\u0019\u0001\u0000\u0000\u0000\u00069\u0001\u0000\u0000"+
		"\u0000\bZ\u0001\u0000\u0000\u0000\n\u000f\u0003\u0002\u0001\u0000\u000b"+
		"\u000f\u0003\u0004\u0002\u0000\f\u000f\u0003\u0006\u0003\u0000\r\u000f"+
		"\u0003\b\u0004\u0000\u000e\n\u0001\u0000\u0000\u0000\u000e\u000b\u0001"+
		"\u0000\u0000\u0000\u000e\f\u0001\u0000\u0000\u0000\u000e\r\u0001\u0000"+
		"\u0000\u0000\u000f\u0012\u0001\u0000\u0000\u0000\u0010\u000e\u0001\u0000"+
		"\u0000\u0000\u0010\u0011\u0001\u0000\u0000\u0000\u0011\u0001\u0001\u0000"+
		"\u0000\u0000\u0012\u0010\u0001\u0000\u0000\u0000\u0013\u0014\u0007\u0000"+
		"\u0000\u0000\u0014\u0015\u0005\u000b\u0000\u0000\u0015\u0018\u0005\f\u0000"+
		"\u0000\u0016\u0018\u0007\u0000\u0000\u0000\u0017\u0013\u0001\u0000\u0000"+
		"\u0000\u0017\u0016\u0001\u0000\u0000\u0000\u0018\u0003\u0001\u0000\u0000"+
		"\u0000\u0019\u001b\u0005\u0002\u0000\u0000\u001a\u001c\u0005\r\u0000\u0000"+
		"\u001b\u001a\u0001\u0000\u0000\u0000\u001b\u001c\u0001\u0000\u0000\u0000"+
		"\u001c\u001d\u0001\u0000\u0000\u0000\u001d\u001f\u0005\u0007\u0000\u0000"+
		"\u001e \u0005\r\u0000\u0000\u001f\u001e\u0001\u0000\u0000\u0000\u001f"+
		" \u0001\u0000\u0000\u0000 !\u0001\u0000\u0000\u0000!#\u0003\u0002\u0001"+
		"\u0000\"$\u0005\r\u0000\u0000#\"\u0001\u0000\u0000\u0000#$\u0001\u0000"+
		"\u0000\u0000$%\u0001\u0000\u0000\u0000%\'\u0005\b\u0000\u0000&(\u0005"+
		"\r\u0000\u0000\'&\u0001\u0000\u0000\u0000\'(\u0001\u0000\u0000\u0000("+
		")\u0001\u0000\u0000\u0000)*\u0005\t\u0000\u0000*+\u0003\u0000\u0000\u0000"+
		"+7\u0005\n\u0000\u0000,.\u0005\r\u0000\u0000-,\u0001\u0000\u0000\u0000"+
		"-.\u0001\u0000\u0000\u0000./\u0001\u0000\u0000\u0000/1\u0005\u0005\u0000"+
		"\u000002\u0005\r\u0000\u000010\u0001\u0000\u0000\u000012\u0001\u0000\u0000"+
		"\u000023\u0001\u0000\u0000\u000034\u0005\t\u0000\u000045\u0003\u0000\u0000"+
		"\u000056\u0005\n\u0000\u000068\u0001\u0000\u0000\u00007-\u0001\u0000\u0000"+
		"\u000078\u0001\u0000\u0000\u00008\u0005\u0001\u0000\u0000\u00009;\u0005"+
		"\u0003\u0000\u0000:<\u0005\r\u0000\u0000;:\u0001\u0000\u0000\u0000;<\u0001"+
		"\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000=?\u0005\u0007\u0000\u0000"+
		">@\u0005\r\u0000\u0000?>\u0001\u0000\u0000\u0000?@\u0001\u0000\u0000\u0000"+
		"@A\u0001\u0000\u0000\u0000AC\u0005\f\u0000\u0000BD\u0005\r\u0000\u0000"+
		"CB\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000"+
		"\u0000EF\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GI\u0005\u0004"+
		"\u0000\u0000HJ\u0005\r\u0000\u0000IH\u0001\u0000\u0000\u0000JK\u0001\u0000"+
		"\u0000\u0000KI\u0001\u0000\u0000\u0000KL\u0001\u0000\u0000\u0000LM\u0001"+
		"\u0000\u0000\u0000MO\u0003\u0002\u0001\u0000NP\u0005\r\u0000\u0000ON\u0001"+
		"\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000PQ\u0001\u0000\u0000\u0000"+
		"QS\u0005\b\u0000\u0000RT\u0005\r\u0000\u0000SR\u0001\u0000\u0000\u0000"+
		"ST\u0001\u0000\u0000\u0000TU\u0001\u0000\u0000\u0000UV\u0005\t\u0000\u0000"+
		"VW\u0003\u0000\u0000\u0000WX\u0005\n\u0000\u0000X\u0007\u0001\u0000\u0000"+
		"\u0000Y[\u0007\u0001\u0000\u0000ZY\u0001\u0000\u0000\u0000[\\\u0001\u0000"+
		"\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000]\t"+
		"\u0001\u0000\u0000\u0000\u0011\u000e\u0010\u0017\u001b\u001f#\'-17;?E"+
		"KOS\\";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}