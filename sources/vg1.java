// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vg1 implements kd2 {
    public final /* synthetic */ ah1 a;

    public vg1(ah1 ah1Var) {
        this.a = ah1Var;
    }

    @Override // kd2
    public final boolean C1(um umVar) {
        return false;
    }

    @Override // kd2
    public final boolean E(qd2 qd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // kd2
    public final boolean F0(qd2 qd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // kd2
    public final void H(qd2 qd2Var, int i, float f, float f2, boolean z) {
        k97 k97Var = qd2Var.getMessageObject().C;
        long B0 = k97.B0(k97Var.k);
        dh1 dh1Var = this.a.n;
        if (B0 == (-dh1Var.f.id)) {
            for (int i2 = 0; i2 < dh1Var.q0.size(); i2++) {
                k97 k97Var2 = (k97) dh1Var.q0.get(i2);
                if (k97Var2 != null && k97Var2.U != 1 && k97Var2.M1() == k97Var.M1()) {
                    dh1Var.c1(k97Var2);
                    return;
                }
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", dh1Var.f.id);
        bundle.putInt("message_id", k97Var.M1());
        dh1Var.presentFragment(new gw1(bundle));
    }

    @Override // kd2
    public final void H0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        k97 messageObject = qd2Var.getMessageObject();
        dh1 dh1Var = this.a.n;
        if (dh1Var.r0.contains(Long.valueOf(messageObject.T))) {
            dh1Var.r0.remove(Long.valueOf(messageObject.T));
        } else {
            dh1Var.r0.add(Long.valueOf(messageObject.T));
        }
        dh1Var.a1(true);
        dh1Var.O0();
        dh1Var.F.f();
    }

    @Override // kd2
    public final xk8 I1() {
        return null;
    }

    @Override // kd2
    public final boolean J() {
        return false;
    }

    @Override // kd2
    public final void K(qd2 qd2Var, CharacterStyle characterStyle, boolean z) {
        TLRPC.WebPage webPage;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        dh1 dh1Var = this.a.n;
        if (characterStyle != null) {
            k97 messageObject = qd2Var.getMessageObject();
            if (characterStyle instanceof bgc) {
                ((bgc) characterStyle).a();
                if (ul.E3()) {
                    Toast.makeText(dh1Var.getParentActivity(), fg6.M0(2131743789, null), 0).show();
                    return;
                }
                return;
            }
            if (characterStyle instanceof fgc) {
                Long A = Utilities.A(((fgc) characterStyle).getURL());
                long longValue = A.longValue();
                if (longValue > 0) {
                    i4 = ((e) dh1Var).currentAccount;
                    TLRPC.User X1 = qh7.s1(i4).X1(A);
                    if (X1 != null) {
                        i5 = ((e) dh1Var).currentAccount;
                        qh7.s1(i5).J3(X1, null, dh1Var, 0);
                        return;
                    }
                    return;
                }
                i2 = ((e) dh1Var).currentAccount;
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i3 = ((e) dh1Var).currentAccount;
                    qh7.s1(i3).J3(null, M0, dh1Var, 0);
                    return;
                }
                return;
            }
            if (characterStyle instanceof cgc) {
                String url = ((cgc) characterStyle).getURL();
                if (url.startsWith("@")) {
                    i = ((e) dh1Var).currentAccount;
                    qh7.s1(i).I3(url.substring(1), dh1Var, 0, null);
                    return;
                } else {
                    if (url.startsWith("#")) {
                        xl3 xl3Var = new xl3(null);
                        xl3Var.p2 = url;
                        dh1Var.presentFragment(xl3Var);
                        return;
                    }
                    return;
                }
            }
            String url2 = ((URLSpan) characterStyle).getURL();
            if (z) {
                qy0 i6 = er8.i(dh1Var.getParentActivity(), false, 1, null);
                i6.O = url2;
                i6.P = false;
                CharSequence[] charSequenceArr = {fg6.M0(2131747492, null), fg6.M0(2131751725, null)};
                ci ciVar = new ci((Object) this, (Object) url2, (byte) 2);
                i6.L = charSequenceArr;
                i6.K = ciVar;
                dh1Var.showDialog(i6);
                return;
            }
            if (characterStyle instanceof egc) {
                String url3 = ((egc) characterStyle).getURL();
                if (q11.h(url3)) {
                    q11.q(dh1Var.getParentActivity(), url3, true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                String M02 = fg6.M0(2131747454, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M02;
                wdVar.U = fg6.a0(null, null, 2131747457, url3);
                alertDialog$Builder.j(fg6.M0(2131747492, null), new l11((Object) dh1Var, (Object) url3, (byte) 6));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                dh1Var.showDialog(wdVar);
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && (webPage = messageMedia.webpage) != null && webPage.cached_page != null) {
                String lowerCase = url2.toLowerCase();
                String lowerCase2 = messageObject.k.media.webpage.url.toLowerCase();
                if ((q11.j(lowerCase, false, false) || lowerCase.contains("t.me/iv")) && (lowerCase.contains(lowerCase2) || lowerCase2.contains(lowerCase))) {
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                        dh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                        return;
                    }
                    return;
                }
            }
            q11.q(dh1Var.getParentActivity(), url2, true);
        }
    }

    @Override // kd2
    public final boolean K1(long j) {
        return false;
    }

    @Override // kd2
    public final boolean L() {
        return false;
    }

    @Override // kd2
    public final int M() {
        return 0;
    }

    @Override // kd2
    public final String N0(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final int O(qd2 qd2Var) {
        return 0;
    }

    @Override // kd2
    public final boolean Q1(k97 k97Var) {
        return true;
    }

    @Override // kd2
    public final pw1 R() {
        return null;
    }

    @Override // kd2
    public final boolean R0(qd2 qd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // kd2
    public final void S1(qd2 qd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        int i2;
        dh1 dh1Var = this.a.n;
        if (chat == null || chat == dh1Var.f) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i != 0) {
            bundle.putInt("message_id", i);
        }
        i2 = ((e) dh1Var).currentAccount;
        if (qh7.s1(i2).C(bundle, dh1Var, null, null)) {
            dh1Var.presentFragment(new gw1(bundle), true);
        }
    }

    @Override // kd2
    public final boolean U1(qd2 qd2Var, TLRPC.User user) {
        int i;
        int i2;
        bd0 b;
        dh1 dh1Var = this.a.n;
        if (user != null) {
            long j = user.id;
            i = ((e) dh1Var).currentAccount;
            if (j != uic.h(i).e()) {
                hd0[] hd0VarArr = {hd0.d, hd0.h};
                TLRPC.UserFull Y1 = dh1Var.getMessagesController().Y1(user.id);
                if (Y1 != null) {
                    b = bd0.c(user, Y1, hd0VarArr);
                } else {
                    i2 = ((e) dh1Var).classGuid;
                    b = bd0.b(user, i2, hd0VarArr);
                }
                if (dl4.i(b)) {
                    dl4.t().J((ViewGroup) dh1Var.fragmentView, dh1Var.getResourceProvider(), b, new l11(this, qd2Var, user));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kd2
    public final void V(qd2 qd2Var, TLRPC.User user, float f, float f2) {
        int i;
        if (user != null) {
            long j = user.id;
            i = ((e) this.a.n).currentAccount;
            if (j != uic.h(i).e()) {
                a(user);
            }
        }
    }

    @Override // kd2
    public final boolean V1(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final boolean Y() {
        return false;
    }

    @Override // kd2
    public final CharacterStyle Z(qd2 qd2Var) {
        return null;
    }

    @Override // kd2
    public final void Z1(qd2 qd2Var, float f, float f2) {
        dh1 dh1Var = this.a.n;
        int i = dh1.R0;
        dh1Var.M0(qd2Var, 0.0f, 0.0f);
    }

    public final void a(TLRPC.User user) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", user.id);
        dh1 dh1Var = this.a.n;
        long j = user.id;
        int i = dh1.R0;
        dh1Var.J0(bundle, j);
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        profileActivity.I3(0);
        dh1Var.presentFragment(profileActivity);
    }

    @Override // kd2
    public final boolean b() {
        return true;
    }

    @Override // kd2
    public final boolean b0() {
        return true;
    }

    @Override // kd2
    public final void c1(qd2 qd2Var) {
        ah1 ah1Var = this.a;
        dh1 dh1Var = ah1Var.n;
        if (dh1Var.getParentActivity() == null) {
            return;
        }
        dh1Var.showDialog(qla.B0(ah1Var.c, qd2Var.getMessageObject(), null, se2.T(dh1Var.f) && !dh1Var.f.megagroup, null));
    }

    @Override // kd2
    public final boolean f() {
        return true;
    }

    @Override // kd2
    public final void g() {
        a.t();
        boolean z = j21.a;
        a.q();
        q11.u(this.a.n.getParentActivity(), j21.g);
    }

    @Override // kd2
    public final boolean h2(int i) {
        return false;
    }

    @Override // kd2
    public final boolean i2(qd2 qd2Var, k97 k97Var) {
        if (k97.R4(k97Var.k) || k97Var.h4()) {
            boolean V = MediaController.z().V(k97Var);
            MediaController.z().u0(null, false);
            return V;
        }
        if (k97Var.J3()) {
            return MediaController.z().q0(this.a.n.q0, k97Var, 0L, true, null, 0L);
        }
        return false;
    }

    @Override // kd2
    public final boolean j0(qd2 qd2Var, boolean z) {
        return false;
    }

    @Override // kd2
    public final utb k2() {
        return null;
    }

    @Override // kd2
    public final boolean l1() {
        return false;
    }

    @Override // kd2
    public final /* synthetic */ boolean m1(k97 k97Var) {
        return iq1.a(k97Var);
    }

    @Override // kd2
    public final boolean n0(qd2 qd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // kd2
    public final boolean n1(qd2 qd2Var, int i) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f3, code lost:
    
        if (r13.exists() == false) goto L51;
     */
    @Override // kd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(qd2 qd2Var, float f, float f2, boolean z) {
        int i;
        File file;
        dh1 dh1Var = this.a.n;
        k97 messageObject = qd2Var.getMessageObject();
        if (k97.k1(messageObject.k) != null) {
            dh1Var.showDialog(new icb(dh1Var.getParentActivity(), dh1Var, k97.k1(messageObject.k), null, null, null));
            return;
        }
        File file2 = null;
        if (k97.L4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.a5()) || k97.u3(messageObject.k))) {
            PhotoViewer.r0().T1(null, dh1Var, null);
            PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, dh1Var.D0);
            return;
        }
        int i2 = messageObject.D;
        if (i2 == 3) {
            try {
                String str = messageObject.k.attachPath;
                if (str != null && str.length() != 0) {
                    file2 = new File(messageObject.k.attachPath);
                }
                if (file2 == null || !file2.exists()) {
                    df4 fileLoader = dh1Var.getFileLoader();
                    TLRPC.Message message = messageObject.k;
                    fileLoader.getClass();
                    file2 = df4.O(message, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity = dh1Var.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                dh1Var.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception unused) {
                int i3 = dh1.R0;
                dh1Var.K0(messageObject);
                return;
            }
        }
        if (i2 == 4) {
            if (ul.J1(dh1Var)) {
                lh6 lh6Var = new lh6(0);
                lh6Var.G0(messageObject);
                dh1Var.presentFragment(lh6Var);
                return;
            }
            return;
        }
        if (i2 == 9 || i2 == 0) {
            if (messageObject.J0().toLowerCase().endsWith("attheme")) {
                String str2 = messageObject.k.attachPath;
                if (str2 != null && str2.length() != 0) {
                    file = new File(messageObject.k.attachPath);
                }
                file = null;
                if (file == null) {
                    df4 fileLoader2 = dh1Var.getFileLoader();
                    TLRPC.Message message2 = messageObject.k;
                    fileLoader2.getClass();
                    File O = df4.O(message2, false, true);
                    if (O.exists()) {
                        file = O;
                    }
                }
                rs rsVar = dh1Var.y;
                if (rsVar != null) {
                    if (rsVar.M0() < dh1Var.y.A() - 1) {
                        dh1Var.i0 = dh1Var.y.K0();
                        md9 md9Var = (md9) dh1Var.w.L(dh1Var.i0);
                        if (md9Var != null) {
                            dh1Var.j0 = md9Var.a.getTop();
                        } else {
                            dh1Var.i0 = -1;
                        }
                    } else {
                        dh1Var.i0 = -1;
                    }
                }
                rvb u = svb.u(file, messageObject.J0(), null, true);
                if (u != null) {
                    dh1Var.presentFragment(new jyb(u));
                    return;
                }
                dh1Var.i0 = -1;
            }
            try {
                ul.t2(messageObject, dh1Var.getParentActivity(), null, false);
            } catch (Exception unused2) {
                int i4 = dh1.R0;
                dh1Var.K0(messageObject);
            }
        }
    }

    @Override // kd2
    public final boolean r0(qd2 qd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // kd2
    public final String t(long j) {
        return null;
    }

    @Override // kd2
    public final void t1(qd2 qd2Var, int i) {
        TLRPC.WebPage webPage;
        int i2;
        dh1 dh1Var = this.a.n;
        k97 messageObject = qd2Var.getMessageObject();
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = messageObject.L1;
        if (tL_channelAdminLogEvent != null && (tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionEditMessage)) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -k97.B0(messageObject.k));
            bundle.putInt("message_id", messageObject.M1());
            gw1 gw1Var = new gw1(bundle);
            if (se2.c0(dh1Var.f)) {
                long B0 = k97.B0(messageObject.k);
                i2 = ((e) dh1Var).currentAccount;
                vr4.a(gw1Var, fk7.a(B0, k97.c2(i2, messageObject.k, true, false)));
            }
            dh1Var.presentFragment(gw1Var);
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia = messageObject.k.media;
            if (messageMedia == null || (webPage = messageMedia.webpage) == null || webPage.cached_page == null) {
                return;
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                dh1Var.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        if (i != 5) {
            TLRPC.MessageMedia messageMedia2 = messageObject.k.media;
            if (messageMedia2 == null || messageMedia2.webpage == null) {
                return;
            }
            q11.u(dh1Var.getParentActivity(), messageObject.k.media.webpage.url);
            return;
        }
        TLRPC.User X1 = dh1Var.getMessagesController().X1(Long.valueOf(messageObject.k.media.user_id));
        TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
        String str = messageMedia3.vcard;
        String str2 = messageMedia3.first_name;
        String str3 = messageMedia3.last_name;
        try {
            File h1 = ul.h1();
            h1.mkdirs();
            File file = new File(h1, "vcard.vcf");
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            bufferedWriter.write(str);
            bufferedWriter.close();
            dh1Var.showDialog(new ge8(dh1Var, null, X1, null, file, null, str2, str3, null));
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kd2
    public final void u(qd2 qd2Var, float f, float f2) {
        dh1 dh1Var = this.a.n;
        int i = dh1.R0;
        dh1Var.M0(qd2Var, 0.0f, 0.0f);
    }

    @Override // kd2
    public final boolean v0(qd2 qd2Var) {
        return false;
    }

    @Override // kd2
    public final void v1(k97 k97Var, String str, String str2, String str3, String str4, int i, int i2) {
        dh1 dh1Var = this.a.n;
        rx3.D0(dh1Var, k97Var, dh1Var.D0, str2, str3, str4, str, i, i2, -1, false);
    }

    @Override // kd2
    public final void w1(qd2 qd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        q11.u(qd2Var.getContext(), str);
    }

    @Override // kd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // kd2
    public final boolean y1() {
        return false;
    }

    @Override // kd2
    public final void A(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void B1() {
    }

    @Override // kd2
    public final void F1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void G(qd2 qd2Var) {
    }

    @Override // kd2
    public final void H1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void J0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void M1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void N(qd2 qd2Var) {
    }

    @Override // kd2
    public final void O0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void P(qd2 qd2Var) {
    }

    @Override // kd2
    public final void S(k97 k97Var) {
    }

    @Override // kd2
    public final void S0() {
    }

    @Override // kd2
    public final void W0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void X(int i) {
    }

    @Override // kd2
    public final void a1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void c0(k97 k97Var) {
    }

    @Override // kd2
    public final void c2() {
    }

    @Override // kd2
    public final void d2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void f0(String str) {
    }

    @Override // kd2
    public final void i0(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void j2() {
    }

    @Override // kd2
    public final void k(qd2 qd2Var) {
    }

    @Override // kd2
    public final void l2(qd2 qd2Var) {
    }

    @Override // kd2
    public final void p1(h97 h97Var) {
    }

    @Override // kd2
    public final void q() {
    }

    @Override // kd2
    public final void q0() {
    }

    @Override // kd2
    public final void x1(qd2 qd2Var) {
    }

    @Override // kd2
    public final void A1(qd2 qd2Var, lr0 lr0Var) {
    }

    @Override // kd2
    public final void J1(String str, String str2) {
    }

    @Override // kd2
    public final void L1(qd2 qd2Var, ga8 ga8Var) {
    }

    @Override // kd2
    public final void T(qd2 qd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // kd2
    public final void T1(qd2 qd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // kd2
    public final void g0(qd2 qd2Var, int i) {
    }

    @Override // kd2
    public final void k0(qd2 qd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // kd2
    public final void o1(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void t0(qd2 qd2Var, long j) {
    }

    @Override // kd2
    public final void z0(qd2 qd2Var, boolean z) {
    }

    @Override // kd2
    public final void E1(qd2 qd2Var, TLObject tLObject, boolean z) {
    }

    @Override // kd2
    public final void F(qd2 qd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // kd2
    public final void M0(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void g2(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void i1(qd2 qd2Var, float f, float f2) {
    }

    @Override // kd2
    public final void m0(qd2 qd2Var, int i, int i2) {
    }

    @Override // kd2
    public final void u1(qd2 qd2Var, boolean z, boolean z2) {
    }

    @Override // kd2
    public final void m(qd2 qd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // kd2
    public final void z(qd2 qd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // kd2
    public final void X0(qd2 qd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override // kd2
    public final void e1(qd2 qd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }
}
