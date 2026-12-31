// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.SpannableString;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class y72 implements sj9, qi7, te, def, n8, cs8, ar2, OnFailureListener, q4a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, gb9, nb6, mb6, yb3, z94, wq5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y72(cl clVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = clVar;
        this.c = obj;
    }

    @Override // yb3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.b;
        jm2 jm2Var = (jm2) this.c;
        jm2Var.getClass();
        if (x44.h(mediaCodecInfo, str, jm2Var)) {
            return 0;
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // cs8
    public final void b(oj3 oj3Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                pm.h3(new qo1((Object) spannableString, (Object) oj3Var, obj, (byte) 24));
                break;
            default:
                pm.h3(new qo1((Object) spannableString, (Object) oj3Var, obj, (byte) 25));
                break;
        }
    }

    @Override // n8
    public final void c() {
        ee2 ee2Var = (ee2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (ee2Var.c != null) {
            ee2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            ee2Var.a();
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override // sj9
    public final wx5 d(gk9 gk9Var) {
        uh2 uh2Var = (uh2) this.b;
        wue wueVar = (wue) this.c;
        b82 b82Var = (b82) uh2Var.c;
        wx5 wx5Var = new wx5(b82Var, wueVar, gk9Var, false, false, true);
        b82Var.W = wx5Var;
        return wx5Var;
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).y0((Context) obj, view, i, f);
                break;
            default:
                ((jl3) obj2).W3((il3) obj, view, i);
                break;
        }
    }

    @Override // def
    public final void f(t0c t0cVar) {
        ((ce2) this.b).m0(t0cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override // wq5
    public final void g(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        ts9 ts9Var = (ts9) this.b;
        ImageReceiver imageReceiver = (ImageReceiver) this.c;
        ts9Var.a(canvas, bitmap, bitmapShader, imageReceiver.O0, imageReceiver.P0, imageReceiver.Q0, f, i2, i3);
    }

    @Override // nb6
    public final void h(Object obj, rm4 rm4Var) {
        dl dlVar = (dl) obj;
        dlVar.y((e84) this.c, new uh2(rm4Var, ((ua3) this.b).e));
    }

    @Override // z94
    public final w94[] i(Uri uri, Map map) {
        kd3 kd3Var = (kd3) this.b;
        qq4 qq4Var = (qq4) this.c;
        return new w94[]{kd3Var.c.l(qq4Var) ? new phb(kd3Var.c.v(qq4Var), null) : new jd3(qq4Var)};
    }

    @Override // mb6
    public final void invoke(Object obj) {
        byte b = this.a;
        cl clVar = (cl) this.b;
        switch (b) {
            case 20:
                ((dl) obj).u(clVar, (ax6) this.c);
                break;
            default:
                ((dl) obj).onRenderedFirstFrame(clVar);
                break;
        }
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        by4 yx4Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                w23 w23Var = (w23) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof pp) && y23.b.contains(Integer.valueOf(((pp) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        yx4Var = new yx4(str2);
                    }
                    yx4Var = new ay4(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        yx4Var = new as7(str2);
                    }
                    yx4Var = new ay4(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        yx4Var = new cy4(str2);
                    }
                    yx4Var = new ay4(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (m33.a(cancellationSignal)) {
                    return;
                }
                w23Var.f().execute(new v23(w23Var, yx4Var, b2));
                return;
            default:
                d33 d33Var = (d33) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof pp) && y23.b.contains(Integer.valueOf(((pp) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                e13 c13Var = str3.equals("CREATE_CANCELED") ? new c13(str4) : str3.equals("CREATE_INTERRUPTED") ? new g13(str4) : new d13(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (m33.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = d33Var.g;
                if (executor != null) {
                    executor.execute(new c33(d33Var, c13Var, b2));
                    return;
                } else {
                    lv5.f("executor");
                    throw null;
                }
        }
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        String str = (String) this.b;
        mq2 mq2Var = (mq2) this.c;
        try {
            Trace.beginSection(str);
            return mq2Var.f.p0(hm2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ga2 ga2Var = (ga2) obj2;
                b4e b4eVar = new b4e();
                b4eVar.channel = gg7.k1((iqb) obj);
                b4eVar.username = "";
                ga2Var.getConnectionsManager().sendRequest(b4eVar, new v92(ga2Var, b2), 64);
                break;
            case 10:
                nu2 nu2Var = (nu2) obj2;
                s8d s8dVar = (s8d) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(s8dVar);
                nu2Var.getContactsController().i(arrayList, true);
                s8dVar.contact = false;
                nu2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).q0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                s8d s8dVar2 = (s8d) obj;
                vu2 vu2Var = contactsActivity.Y;
                if (vu2Var != null) {
                    vu2Var.b(s8dVar2);
                    contactsActivity.Y = null;
                    break;
                }
                break;
            case 25:
                ((uh3) obj2).v0((s8d) obj);
                break;
            case 26:
                cw6 mediaDataController = ((jl3) obj2).getMediaDataController();
                long j = ((s8d) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((v1d) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        l5e l5eVar = new l5e();
                        l5eVar.category = w1d.a;
                        l5eVar.peer = mediaDataController.getMessagesController().n1(j);
                        byte b3 = 2;
                        mediaDataController.getConnectionsManager().sendRequest(l5eVar, new mf1(b3));
                        mediaDataController.getMessagesStorage().a.b(new wu6(mediaDataController, j, b3));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        break;
                    }
                }
                break;
            default:
                mf7 mf7Var = (mf7) obj;
                dge dgeVar = new dge();
                dgeVar.id = mf7Var.a;
                jl3 jl3Var = (jl3) ((uh2) obj2).c;
                jl3Var.getConnectionsManager().sendRequest(dgeVar, null);
                jl3Var.getMessagesController().x4(mf7Var);
                wi7 messagesStorage = jl3Var.getMessagesStorage();
                messagesStorage.a.b(new zf7(messagesStorage, mf7Var, (byte) 11));
                break;
        }
    }

    @Override // qi7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                u92 u92Var = (u92) obj2;
                u92Var.getClass();
                ((bf) obj).dismiss();
                u92Var.S0 = false;
                if (j != 0) {
                    u92Var.A0 = j;
                    iqb O0 = u92Var.getMessagesController().O0(Long.valueOf(j));
                    u92Var.B0 = O0;
                    lqb lqbVar = u92Var.C0;
                    if (lqbVar != null) {
                        lqbVar.hidden_prehistory = true;
                    }
                    boolean z = O0.forum_tabs != u92Var.L0;
                    boolean z2 = O0.forum_sidebar != u92Var.M0;
                    u92Var.getMessagesController().t5(u92Var.A0, u92Var.J0, u92Var.L0, u92Var.M0);
                    iqb iqbVar = u92Var.B0;
                    iqbVar.forum = u92Var.J0;
                    iqbVar.forum_tabs = u92Var.L0;
                    iqbVar.forum_sidebar = u92Var.M0;
                    if (z || z2) {
                        u92Var.C0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                ea2 ea2Var = (ea2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    wa2 wa2Var = (wa2) ((st) ea2Var.H).e;
                    if (wa2Var.s) {
                        wa2Var.w.set(0, wa2Var.getMessagesController().O0(Long.valueOf(j)));
                    } else {
                        wa2Var.I = j;
                        wa2Var.f = wa2Var.getMessagesController().O0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                wa2 wa2Var2 = (wa2) obj2;
                qg5 qg5Var = (qg5) obj;
                if (j != 0) {
                    wa2Var2.getMessagesController().u5(j, false);
                    wa2Var2.k0(wa2Var2.getMessagesController().O0(Long.valueOf(j)), qg5Var);
                    break;
                }
                break;
        }
    }

    @Override // gb9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ y72(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ y72(ContactsActivity contactsActivity, s8d s8dVar, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = s8dVar;
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        ((DataChannel) this.b).lambda$registerObserver$0((DataChannel.Observer) this.c);
    }
}
