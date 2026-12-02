// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements nu7, qu2, ed, OnFailureListener, a39, ihb, kv6, mi0 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
    }

    @Override // a39
    public final void a(ri0 ri0Var, List list) {
        gl.d3(new ce7(this.a, (Object) ri0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // kv6
    public final void b(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        i6a i6aVar = (i6a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((jv6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((jv6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = i6aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((jv6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(o99.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // qu2
    public final void d(ri0 ri0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        jc7 jc7Var = (jc7) this.e;
        if (ri0Var.a == 0) {
            zd4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                jc7Var.run();
                return;
            }
            return;
        }
        zd4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + ri0Var.a + " " + ri0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            jc7Var.run();
        }
    }

    @Override // nu7
    public final void e(pu7 pu7Var, int i) {
        ij.c((o51) this.a, (pu7) this.b, (pu7) this.c, (pu7) this.d, (pu7) this.e);
    }

    @Override // mi0
    public final void f(ri0 ri0Var, List list) {
        gl.d3(new ce7(this.a, (Object) list, this.b, this.c, this.d, (Object) ri0Var, this.e, (byte) 19));
    }

    @Override // ihb
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        li4 li4Var = (li4) this.a;
        RectF rectF2 = (RectF) this.b;
        b09 b09Var = (b09) this.c;
        RectF rectF3 = (RectF) this.d;
        b09 b09Var2 = (b09) this.e;
        RectF rectF4 = b09Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = b09Var2.m;
        rectF3.set(rectF5);
        rectF4.set(rectF);
        try {
            float width = rectF.width() / rectF2.width();
            float centerX = rectF.centerX() - ((((1.0f - f) * 2.0f) + width) * (rectF2.centerX() - rectF3.centerX()));
            float centerY = rectF.centerY();
            float width2 = (rectF3.width() / 2.0f) * width;
            float height = (rectF3.height() / 2.0f) * width;
            rectF5.set(centerX - width2, centerY - height, centerX + width2, centerY + height);
        } catch (Exception unused) {
        }
        ev8 ev8Var = (ev8) li4Var.b;
        int i = ProfileStoriesView.t0;
        ev8Var.a(canvas, b09Var, b09Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ox4 ox4Var = (ox4) this.a;
        kx4 kx4Var = (kx4) this.b;
        l33 l33Var = (l33) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        ox4Var.getClass();
        for (o33 o33Var : ox4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new t33(kx4Var.e).g(ox4Var, cancellationSignal, executor, l33Var);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ky0 ky0Var = (ky0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        jy0 jy0Var = (jy0) this.c;
        vhc vhcVar = (vhc) this.d;
        hd[] hdVarArr = (hd[]) this.e;
        zArr[0] = true;
        ky0Var.h(ky0Var.x, jy0Var, true);
        vhcVar.a(Boolean.TRUE);
        hdVarArr[0].dismiss();
    }
}
