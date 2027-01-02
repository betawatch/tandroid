// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements te, ct2, vjf, qj7, tjf, rt6, meb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xg(int i, Context context, jpd jpdVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = jpdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // ct2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        l9a l9aVar;
        gz6 gz6Var = (gz6) this.c;
        ey6 ey6Var = (ey6) this.d;
        try {
            l9aVar = (l9a) ((f96) obj).get();
            d7i.l(l9aVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            dog.h("MediaSessionStub", "Session operation failed", e);
            l9aVar = new l9a(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            dog.h("MediaSessionStub", "Session operation cancelled", e2);
            l9aVar = new l9a(1);
        } catch (ExecutionException e3) {
            e = e3;
            dog.h("MediaSessionStub", "Session operation failed", e);
            l9aVar = new l9a(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        a17.W(gz6Var, ey6Var, this.b, l9aVar);
    }

    @Override // qj7
    public final void b(Canvas canvas) {
        zk9 zk9Var = (zk9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = zk9Var.H;
        StaticLayout staticLayout = zk9Var.b;
        ArrayList arrayList = zk9Var.x;
        wna.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        goa.a(canvas, zk9Var.b);
        pn.drawAnimatedEmojis(canvas, zk9Var.b, zk9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // rt6
    public final void c(String str, ArrayList arrayList) {
        wq9 wq9Var = (wq9) this.c;
        HashMap hashMap = (HashMap) this.d;
        k2b k2bVar = (k2b) wq9Var.b;
        int i = k2bVar.T;
        HashMap hashMap2 = k2bVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((qt6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    wq9Var.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        k2bVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                k2bVar.f();
            }
        }
    }

    @Override // tjf
    public final void h(Object obj, dsb dsbVar, Boolean bool) {
        Context context = (Context) this.c;
        jpd jpdVar = (jpd) this.d;
        int i = this.b;
        String W = n57.W(dsbVar, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(W) ? "😀" : W;
        bf bfVar = new bf(3, null, context);
        wle wleVar = new wle();
        wleVar.stickerset = ut6.c0(jpdVar.set);
        wleVar.sticker = ut6.d0(dsbVar, str);
        ConnectionsManager.getInstance(yhf.w0).sendRequest(wleVar, new gv0((Object) bfVar, i, (Object) dsbVar, obj, (Object) wleVar, (byte) 13));
        try {
            bfVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((eo7) this.c).i1(this.b, (ao7) this.d, (zef) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // meb
    public final Object n() {
        xb0 xb0Var = (xb0) this.c;
        ((qg2) xb0Var.d).L((pc0) this.d, this.b + 1, false);
        return null;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                rk rkVar = (rk) obj2;
                fg7 fg7Var = (fg7) obj;
                String trim = rkVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    fg7Var.a(trim);
                    bfVar.dismiss();
                    break;
                } else {
                    pm.E3(rkVar);
                    break;
                }
            case 1:
                k51 k51Var = (k51) obj2;
                cib cibVar = (cib) obj;
                String obj3 = k51Var.getText().toString();
                if (obj3.length() <= 32) {
                    r51 d = r51.d(i2);
                    cib c = d.c(cibVar.link);
                    if (c != null) {
                        dyb dybVar = new dyb();
                        dybVar.message = c.message;
                        dybVar.entities = c.entities;
                        dybVar.title = obj3;
                        d.b(c, dybVar, null);
                    }
                    bfVar.dismiss();
                    break;
                } else {
                    pm.E3(k51Var);
                    break;
                }
            case 2:
                ku1 ku1Var = (ku1) obj2;
                ku1Var.getMessagesController().Q3(ku1Var.e, ku1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                w31 B = d41.B(ku1Var, true, null, null, ku1Var.Na);
                B.j();
                c31 c31Var = B.e;
                c31Var.postDelayed(new m21(c31Var, (byte) 2), 550L);
                break;
            case 3:
                ((ku1) obj2).N9(i2, (n57) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).s0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                vb5 vb5Var = (vb5) ((ya5) obj2).q1.c;
                vb5Var.S2.C(i2, editTextBoldCursor.getText().toString());
                pm.x1(editTextBoldCursor);
                vb5Var.Y0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && pm.L1((e) b50.g(1, arrayList))) {
                    qe6 qe6Var = new qe6(0);
                    qe6Var.P0 = new ri((Object) hashMap, i2, (byte) 10);
                    launchActivity.u0(qe6Var);
                    break;
                }
                break;
            case 8:
                ((qe6) obj2).Q0(900, i2, (w8d) obj);
                break;
            case 11:
                szf.Y0(i2, (ave) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).z0((gt7) obj, i2);
                break;
            case 15:
                k51 k51Var2 = (k51) obj2;
                zpc zpcVar = (zpc) obj;
                String obj4 = k51Var2.getText().toString();
                if (obj4.length() <= 12) {
                    rd7.w1(i2).B4(a69.e(zpcVar), obj4);
                    bfVar.dismiss();
                    break;
                } else {
                    pm.E3(k51Var2);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).s0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ xg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ xg(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
