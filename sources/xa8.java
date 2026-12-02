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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xa8 extends bdb {
    public final /* synthetic */ hib x0;
    public final /* synthetic */ w73 y0;
    public final /* synthetic */ ob8 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa8(ob8 ob8Var, Context context, w73 w73Var, hib hibVar, w73 w73Var2) {
        super(context, w73Var);
        this.z0 = ob8Var;
        this.x0 = hibVar;
        this.y0 = w73Var2;
    }

    @Override // bdb
    public final void F(om omVar) {
        if (omVar != null) {
            ob8 ob8Var = this.z0;
            if (ob8Var.K1 != null) {
                TLRPC.Document document = omVar.document;
                if (document == null) {
                    document = dm.e(ob8Var.w2, omVar.documentId);
                }
                if (document != null) {
                    ta8 ta8Var = ob8Var.W0;
                    w73 w73Var = this.y0;
                    t31 h = new b41(ta8Var, w73Var).h(document, 2, new cr7((Object) this, (Object) this.x0, (Object) w73Var, (byte) 2));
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
            TLRPC.User X1 = zg7.s1(ob8Var.w2).X1(Utilities.A(((jec) characterStyle).getURL()));
            if (X1 != null) {
                zg7.s1(ob8Var.w2).H3(X1, null, eVar, 0);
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
                new b41(ob8Var.W0, this.y0).i(pf6.M0(2131743833, null)).j();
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
                hibVar.L(new oi5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            hibVar.L(new dq6(bundle, null));
            return;
        }
        String c = k11.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            zg7.s1(ob8Var.w2).G3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // bdb
    public final void H(final URLSpan uRLSpan, final View view, ocb ocbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = k11.x(parse, null, null, k11.a(parse.getHost()), null);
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
        final w73 w73Var = this.y0;
        ky0 ky0Var = new ky0(1, (stb) w73Var, context, false);
        ky0Var.F();
        ky0Var.O = str;
        ky0Var.P = false;
        ky0Var.Q = true;
        ob8 ob8Var = this.z0;
        nb8 nb8Var = ob8Var.I1;
        CharSequence[] charSequenceArr = (nb8Var == null || nb8Var.a()) ? new CharSequence[]{pf6.M0(2131747531, null), pf6.M0(2131751724, null)} : new CharSequence[]{pf6.M0(2131747531, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: va8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                xa8 xa8Var = xa8.this;
                if (i == 0) {
                    xa8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    ol.g(url);
                    new b41(xa8Var.z0.W0, w73Var).k(false).j();
                }
            }
        };
        ky0Var.L = charSequenceArr;
        ky0Var.K = onClickListener;
        ky0Var.G0 = new o1(ocbVar, (byte) 29);
        ky0Var.H(xtb.v0(xtb.h5, w73Var));
        ((yhb) ob8Var.K1).h(ky0Var);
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
        final w73 w73Var = this.y0;
        if (document != null) {
            cy5 I = cy5.I(hibVar.w, w73Var, ob8Var.E0);
            I.i = (byte) 3;
            I.d0(-ol.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, pf6.M0(2131744365, null), new Runnable(this) { // from class: ua8
                public final /* synthetic */ xa8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    w73 w73Var2 = w73Var;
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
                            new b41(ob8Var2.W0, w73Var2).Q(R.raw.saved_messages, 36, ol.O2(pf6.M0(2131744364, null), -1, 2, new rc((byte) 15), null)).k(true);
                            break;
                        default:
                            ob8 ob8Var3 = xa8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == ygc.h(ob8Var3.w2).e()) {
                                ug7 ug7Var = MediaController.y().R0;
                                ug7Var.c.add(0, ug7Var.d(document2));
                                ug7Var.e();
                            }
                            ConnectionsManager.getInstance(ob8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new b41(ob8Var3.W0, w73Var2).Q(R.raw.ic_save_to_music, 36, pf6.M0(2131744366, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, pf6.M0(2131744367, null), new Runnable(this) { // from class: ua8
                public final /* synthetic */ xa8 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    w73 w73Var2 = w73Var;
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
                            new b41(ob8Var2.W0, w73Var2).Q(R.raw.saved_messages, 36, ol.O2(pf6.M0(2131744364, null), -1, 2, new rc((byte) 15), null)).k(true);
                            break;
                        default:
                            ob8 ob8Var3 = xa8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == ygc.h(ob8Var3.w2).e()) {
                                ug7 ug7Var = MediaController.y().R0;
                                ug7Var.c.add(0, ug7Var.d(document2));
                                ug7Var.e();
                            }
                            ConnectionsManager.getInstance(ob8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new b41(ob8Var3.W0, w73Var2).Q(R.raw.ic_save_to_music, 36, pf6.M0(2131744366, null)).k(true);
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
            hibVar.L(new bw1(bundle));
            return;
        }
        if (wcbVar.b == null || wcbVar.c == null) {
            t31 Q = new b41(ob8Var.W0, w73Var).Q(R.raw.error, 36, pf6.M0(2131744304, null));
            Q.a = 3;
            Q.k(true);
        } else {
            zg7.s1(ob8Var.w2).O1().f0(wcbVar.c.intValue(), wcbVar.b.longValue(), new iv0((Object) this, (Object) wcbVar, (Object) hibVar, (Object) w73Var, (byte) 14));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        psb psbVar;
        if (z || ol.E3(str)) {
            w73 w73Var = this.y0;
            hib hibVar = this.x0;
            if (i == 0 || i == 2) {
                qj.o0(hibVar.f, str, true, true, true, (!(characterStyle instanceof iec) || (psbVar = ((iec) characterStyle).a) == null || (psbVar.a & 1024) == 0) ? false : true, null, null, w73Var);
                return;
            } else {
                if (i == 1) {
                    qj.o0(hibVar.f, str, true, true, false, false, null, null, w73Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            k11.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            k11.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            k11.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
