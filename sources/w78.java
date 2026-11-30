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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class w78 extends v9b {
    public final /* synthetic */ cfb x0;
    public final /* synthetic */ g63 y0;
    public final /* synthetic */ m88 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w78(m88 m88Var, Context context, g63 g63Var, cfb cfbVar, g63 g63Var2) {
        super(context, g63Var);
        this.z0 = m88Var;
        this.x0 = cfbVar;
        this.y0 = g63Var2;
    }

    @Override // v9b
    public final void F(gm gmVar) {
        if (gmVar != null) {
            m88 m88Var = this.z0;
            if (m88Var.A1 != null) {
                TLRPC.Document document = gmVar.document;
                if (document == null) {
                    document = vl.e(m88Var.m2, gmVar.documentId);
                }
                if (document != null) {
                    s78 s78Var = m88Var.M0;
                    g63 g63Var = this.y0;
                    w21 h = new e31(s78Var, g63Var).h(document, 2, new uu7((Object) this, (Object) this.x0, (Object) g63Var, (byte) 1));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override // v9b
    public final void G(CharacterStyle characterStyle, View view) {
        cfb cfbVar = this.x0;
        e eVar = cfbVar.f;
        boolean z = characterStyle instanceof abc;
        m88 m88Var = this.z0;
        if (z) {
            TLRPC.User X1 = ce7.s1(m88Var.m2).X1(Utilities.A(((abc) characterStyle).getURL()));
            if (X1 != null) {
                ce7.s1(m88Var.m2).I3(X1, null, eVar, 0);
                return;
            }
            return;
        }
        if (!(characterStyle instanceof xac)) {
            if (characterStyle instanceof URLSpan) {
                M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof zac);
                return;
            }
            if (characterStyle instanceof wac) {
                ((wac) characterStyle).a();
                new e31(m88Var.M0, this.y0).i(sc6.M0(2131743839, null)).j();
                return;
            } else {
                if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(view);
                    return;
                }
                return;
            }
        }
        String url = ((xac) characterStyle).getURL();
        if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
            if (url.contains("@")) {
                cfbVar.L(new sf5(url, null));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("hashtag", url);
            cfbVar.L(new jn6(bundle, null));
            return;
        }
        String c = n01.c(url);
        if (c == null) {
            M(0, url, characterStyle, false);
            return;
        }
        String lowerCase = c.toLowerCase();
        if (url.startsWith("@")) {
            ce7.s1(m88Var.m2).H3(lowerCase, eVar, 0, null);
        } else {
            M(0, url, characterStyle, false);
        }
    }

    @Override // v9b
    public final void H(final URLSpan uRLSpan, final View view, epa epaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = n01.x(parse, null, null, n01.a(parse.getHost()), null);
            } catch (Exception e) {
                yc4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            yc4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final g63 g63Var = this.y0;
        nx0 nx0Var = new nx0(1, (kqb) g63Var, context, false);
        nx0Var.J();
        nx0Var.P = str;
        nx0Var.Q = false;
        nx0Var.R = true;
        m88 m88Var = this.z0;
        l88 l88Var = m88Var.y1;
        CharSequence[] charSequenceArr = (l88Var == null || l88Var.a()) ? new CharSequence[]{sc6.M0(2131747536, null), sc6.M0(2131751724, null)} : new CharSequence[]{sc6.M0(2131747536, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: u78
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                w78 w78Var = w78.this;
                if (i == 0) {
                    w78Var.G(uRLSpan, view);
                } else if (i == 1) {
                    gl.g(url);
                    new e31(w78Var.z0.M0, g63Var).k(false).j();
                }
            }
        };
        nx0Var.M = charSequenceArr;
        nx0Var.L = onClickListener;
        nx0Var.I0 = new o1(epaVar, (byte) 28);
        nx0Var.K(pqb.v0(pqb.h5, g63Var));
        ((teb) m88Var.A1).h(nx0Var);
    }

    @Override // v9b
    public final void I(q9b q9bVar) {
        if (q9bVar == null) {
            return;
        }
        final TLRPC.Document document = q9bVar.g;
        final byte b = 1;
        m88 m88Var = this.z0;
        cfb cfbVar = this.x0;
        final g63 g63Var = this.y0;
        if (document != null) {
            gv5 I = gv5.I(cfbVar.w, g63Var, m88Var.u0);
            I.i = (byte) 3;
            I.d0(-gl.M(8.0f), 0.0f);
            final byte b2 = 0;
            I.l(R.drawable.msg_saved, sc6.M0(2131744371, null), new Runnable(this) { // from class: t78
                public final /* synthetic */ w78 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    g63 g63Var2 = g63Var;
                    TLRPC.Document document2 = document;
                    w78 w78Var = this.b;
                    switch (b3) {
                        case 0:
                            m88 m88Var2 = w78Var.z0;
                            eaa B = eaa.B(m88Var2.m2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = pdc.h(m88Var2.m2).e();
                            l88 l88Var = m88Var2.y1;
                            B.q0(caa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, l88Var != null ? l88Var.a : null, null, false));
                            new e31(m88Var2.M0, g63Var2).Q(R.raw.saved_messages, 36, gl.O2(sc6.M0(2131744370, null), -1, 2, new jc((byte) 15), null)).k(true);
                            break;
                        default:
                            m88 m88Var3 = w78Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == pdc.h(m88Var3.m2).e()) {
                                xd7 xd7Var = MediaController.z().R0;
                                xd7Var.c.add(0, xd7Var.d(document2));
                                xd7Var.e();
                            }
                            ConnectionsManager.getInstance(m88Var3.m2).sendRequest(tL_account_saveMusic, null);
                            new e31(m88Var3.M0, g63Var2).Q(R.raw.ic_save_to_music, 36, sc6.M0(2131744372, null)).k(true);
                            break;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(R.drawable.msg_tone_add, sc6.M0(2131744373, null), new Runnable(this) { // from class: t78
                public final /* synthetic */ w78 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    g63 g63Var2 = g63Var;
                    TLRPC.Document document2 = document;
                    w78 w78Var = this.b;
                    switch (b3) {
                        case 0:
                            m88 m88Var2 = w78Var.z0;
                            eaa B = eaa.B(m88Var2.m2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = pdc.h(m88Var2.m2).e();
                            l88 l88Var = m88Var2.y1;
                            B.q0(caa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, l88Var != null ? l88Var.a : null, null, false));
                            new e31(m88Var2.M0, g63Var2).Q(R.raw.saved_messages, 36, gl.O2(sc6.M0(2131744370, null), -1, 2, new jc((byte) 15), null)).k(true);
                            break;
                        default:
                            m88 m88Var3 = w78Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == pdc.h(m88Var3.m2).e()) {
                                xd7 xd7Var = MediaController.z().R0;
                                xd7Var.c.add(0, xd7Var.d(document2));
                                xd7Var.e();
                            }
                            ConnectionsManager.getInstance(m88Var3.m2).sendRequest(tL_account_saveMusic, null);
                            new e31(m88Var3.M0, g63Var2).Q(R.raw.ic_save_to_music, 36, sc6.M0(2131744372, null)).k(true);
                            break;
                    }
                }
            }, false);
            I.c0();
            return;
        }
        if (q9bVar.e && q9bVar.b != null && q9bVar.d != null) {
            Bundle bundle = new Bundle();
            long longValue = q9bVar.b.longValue();
            Long l = q9bVar.b;
            if (longValue >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", q9bVar.d.intValue());
            cfbVar.L(new cv1(bundle));
            return;
        }
        if (q9bVar.b == null || q9bVar.c == null) {
            w21 Q = new e31(m88Var.M0, g63Var).Q(R.raw.error, 36, sc6.M0(2131744310, null));
            Q.a = 3;
            Q.k(true);
        } else {
            ce7.s1(m88Var.m2).O1().f0(q9bVar.c.intValue(), q9bVar.b.longValue(), new ku0((Object) this, (Object) q9bVar, (Object) cfbVar, (Object) g63Var, (byte) 14));
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        hpb hpbVar;
        if (z || gl.E3(str)) {
            g63 g63Var = this.y0;
            cfb cfbVar = this.x0;
            if (i == 0 || i == 2) {
                ij.o0(cfbVar.f, str, true, true, true, (!(characterStyle instanceof zac) || (hpbVar = ((zac) characterStyle).a) == null || (hpbVar.a & 1024) == 0) ? false : true, null, null, g63Var);
                return;
            } else {
                if (i == 1) {
                    ij.o0(cfbVar.f, str, true, true, false, false, null, null, g63Var);
                    return;
                }
                return;
            }
        }
        if (i == 0) {
            n01.s(getContext(), Uri.parse(str), true, true, null);
        } else if (i == 1) {
            n01.s(getContext(), Uri.parse(str), false, false, null);
        } else if (i == 2) {
            n01.s(getContext(), Uri.parse(str), false, true, null);
        }
    }
}
