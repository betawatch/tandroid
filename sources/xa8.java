// default package

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import java.net.URLDecoder;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class xa8 extends bdb {
    public final /* synthetic */ hib x0;
    public final /* synthetic */ x73 y0;
    public final /* synthetic */ ob8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa8(ob8 ob8Var, Context context, x73 x73Var, hib hibVar, x73 x73Var2) {
        super(context, x73Var);
        this.z0 = ob8Var;
        this.x0 = hibVar;
        this.y0 = x73Var2;
    }

    @Override // bdb
    public final void F(pm pmVar) {
        if (pmVar != null) {
            ob8 ob8Var = this.z0;
            if (ob8Var.K1 != null) {
                TLRPC.Document document = pmVar.document;
                if (document == null) {
                    document = em.e(ob8Var.w2, pmVar.documentId);
                }
                if (document != null) {
                    ta8 ta8Var = ob8Var.W0;
                    x73 x73Var = this.y0;
                    u31 h = new c41(ta8Var, x73Var).h(document, 2, new cr7((Object) this, (Object) this.x0, (Object) x73Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // bdb
    public final void G(CharacterStyle characterStyle, View view) {
        hib hibVar = this.x0;
        e eVar = hibVar.f;
        boolean z = characterStyle instanceof jec;
        ob8 ob8Var = this.z0;
        if (z) {
            TLRPC.User X1 = ah7.s1(ob8Var.w2).X1(Utilities.A(((jec) characterStyle).getURL()));
            if (X1 != null) {
                ah7.s1(ob8Var.w2).J3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof gec)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof iec);
                return;
            }
            if (characterStyle instanceof fec) {
                ((fec) characterStyle).a();
                new c41(ob8Var.W0, this.y0).i(qf6.M0(2131743830, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((gec) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                hibVar.L(new pi5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            hibVar.L(new eq6(bundle, null));
            return;
        }
        String c = l11.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            ah7.s1(ob8Var.w2).I3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // bdb
    public final void H(final URLSpan uRLSpan, final View view, jcb jcbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = l11.x(parse, null, null, l11.a(parse.getHost()), null);
            } catch (Exception e) {
                ve4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            ve4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final x73 x73Var = this.y0;
        ly0 ly0Var = new ly0(1, (stb) x73Var, context, false);
        ly0Var.F();
        ly0Var.O = str;
        ly0Var.P = false;
        ly0Var.Q = true;
        ob8 ob8Var = this.z0;
        nb8 nb8Var = ob8Var.I1;
        CharSequence[] charSequenceArr = (nb8Var == null || nb8Var.a()) ? new CharSequence[]{qf6.M0(2131747531, null), qf6.M0(2131751724, null)} : new CharSequence[]{qf6.M0(2131747531, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: va8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                xa8 xa8Var = xa8.this;
                if (i == 0) {
                    xa8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    pl.g(url);
                    new c41(xa8Var.z0.W0, x73Var).k(false).j();
                }
            }
        };
        ly0Var.L = charSequenceArr;
        ly0Var.K = onClickListener;
        ly0Var.G0 = new o1(jcbVar, (byte) 29);
        ly0Var.H(wtb.v0(wtb.h5, x73Var));
        ((yhb) ob8Var.K1).h(ly0Var);
    }

    @Override // bdb
    public final void I(wcb wcbVar) {
        if (wcbVar == null) {
            return;
        }
        final TLRPC.Document document = wcbVar.g;
        final byte b = 1;
        ob8 ob8Var = this.z0;
        hib hibVar = this.x0;
        final x73 x73Var = this.y0;
        if (document != null) {
            dy5 I = dy5.I(hibVar.w, x73Var, ob8Var.E0);
            I.i = (byte) 3;
            I.d0(-pl.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, qf6.M0(2131744362, null), new Runnable(this) { // from class: ua8
                public final /* synthetic */ xa8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    x73 x73Var2 = x73Var;
                    TLRPC.Document document2 = document;
                    xa8 xa8Var = this.b;
                    switch (b3) {
                        case 0:
                            ob8 ob8Var2 = xa8Var.z0;
                            dda B = dda.B(ob8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = ygc.h(ob8Var2.w2).e();
                            nb8 nb8Var = ob8Var2.I1;
                            B.q0(bda.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, nb8Var != null ? nb8Var.a : null, null, false));
                            new c41(ob8Var2.W0, x73Var2).Q(R.raw.saved_messages, 36, pl.P2(qf6.M0(2131744361, null), -1, 2, new sc((byte) 15), null)).k(true);
                            break;
                        default:
                            ob8 ob8Var3 = xa8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == ygc.h(ob8Var3.w2).e()) {
                                vg7 vg7Var = MediaController.z().R0;
                                vg7Var.c.add(0, vg7Var.d(document2));
                                vg7Var.e();
                            }
                            ConnectionsManager.getInstance(ob8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new c41(ob8Var3.W0, x73Var2).Q(R.raw.ic_save_to_music, 36, qf6.M0(2131744363, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, qf6.M0(2131744364, null), new Runnable(this) { // from class: ua8
                public final /* synthetic */ xa8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    x73 x73Var2 = x73Var;
                    TLRPC.Document document2 = document;
                    xa8 xa8Var = this.b;
                    switch (b3) {
                        case 0:
                            ob8 ob8Var2 = xa8Var.z0;
                            dda B = dda.B(ob8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = ygc.h(ob8Var2.w2).e();
                            nb8 nb8Var = ob8Var2.I1;
                            B.q0(bda.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, nb8Var != null ? nb8Var.a : null, null, false));
                            new c41(ob8Var2.W0, x73Var2).Q(R.raw.saved_messages, 36, pl.P2(qf6.M0(2131744361, null), -1, 2, new sc((byte) 15), null)).k(true);
                            break;
                        default:
                            ob8 ob8Var3 = xa8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == ygc.h(ob8Var3.w2).e()) {
                                vg7 vg7Var = MediaController.z().R0;
                                vg7Var.c.add(0, vg7Var.d(document2));
                                vg7Var.e();
                            }
                            ConnectionsManager.getInstance(ob8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new c41(ob8Var3.W0, x73Var2).Q(R.raw.ic_save_to_music, 36, qf6.M0(2131744363, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (wcbVar.e && wcbVar.b != null && wcbVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = wcbVar.b.longValue();
            Long l = wcbVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", wcbVar.d.intValue());
            hibVar.L(new cw1(bundle));
            return;
        }
        if (wcbVar.b == null || wcbVar.c == null) {
            u31 Q = new c41(ob8Var.W0, x73Var).Q(R.raw.error, 36, qf6.M0(2131744301, null));
            Q.a = 3;
            Q.k(true);
        } else {
            ah7.s1(ob8Var.w2).O1().f0(wcbVar.c.intValue(), wcbVar.b.longValue(), new jv0((Object) this, (Object) wcbVar, (Object) hibVar, (Object) x73Var, (byte) 14));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        psb psbVar;
        if (z || pl.F3(str)) {
            x73 x73Var = this.y0;
            hib hibVar = this.x0;
            if (i == 0 || i == 2) {
                rj.o0(hibVar.f, str, true, true, true, (!(characterStyle instanceof iec) || (psbVar = ((iec) characterStyle).a) == null || (psbVar.a & 1024) == 0) ? false : true, null, null, x73Var);
                return;
            } else {
                if (i == 1) {
                    rj.o0(hibVar.f, str, true, true, false, false, null, null, x73Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            l11.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            l11.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            l11.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
