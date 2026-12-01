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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements mu7, qu2, ed, OnFailureListener, z29, hhb, lv6, mi0 {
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

    @Override // z29
    public final void a(ri0 ri0Var, List list) {
        gl.d3(new ce7(this.a, (Object) ri0Var, (Object) list, this.b, this.c, this.d, this.e, (byte) 13));
    }

    @Override // mi0
    public final void b(ri0 ri0Var, List list) {
        gl.d3(new ce7(this.a, (Object) list, this.b, this.c, this.d, (Object) ri0Var, this.e, (byte) 19));
    }

    @Override // qu2
    public final void d(ri0 ri0Var) {
        Purchase purchase = (Purchase) this.a;
        ArrayList arrayList = (ArrayList) this.b;
        String str = (String) this.c;
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        jc7 jc7Var = (jc7) this.e;
        if (ri0Var.a == 0) {
            ae4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": OK");
            arrayList.add(str);
            if (atomicInteger.get() == arrayList.size()) {
                jc7Var.run();
                return;
            }
            return;
        }
        ae4.b("BillingController.launchBillingFlow, consumed " + purchase.b() + ": " + ri0Var.a + " " + ri0Var.c);
        arrayList.add(null);
        if (atomicInteger.get() == arrayList.size()) {
            jc7Var.run();
        }
    }

    @Override // mu7
    public final void e(ou7 ou7Var, int i) {
        ij.c((o51) this.a, (ou7) this.b, (ou7) this.c, (ou7) this.d, (ou7) this.e);
    }

    @Override // lv6
    public final void f(String str, ArrayList arrayList) {
        TLRPC.TL_availableReaction tL_availableReaction;
        h6a h6aVar = (h6a) this.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.b;
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        Runnable runnable = (Runnable) this.e;
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (((kv6) arrayList.get(i)).a.startsWith("animated_")) {
                    linkedHashSet.add(Long.valueOf(Long.parseLong(((kv6) arrayList.get(i)).a.substring(9))));
                } else {
                    int i2 = h6aVar.a0;
                    if ((i2 == 1 || i2 == 11 || i2 == 2) && (tL_availableReaction = (TLRPC.TL_availableReaction) hashMap.get(((kv6) arrayList.get(i)).a)) != null) {
                        arrayList2.add(m99.c(tL_availableReaction));
                    }
                }
            } catch (Exception unused) {
            }
        }
        runnable.run();
    }

    @Override // hhb
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
        mi4 mi4Var = (mi4) this.a;
        RectF rectF2 = (RectF) this.b;
        a09 a09Var = (a09) this.c;
        RectF rectF3 = (RectF) this.d;
        a09 a09Var2 = (a09) this.e;
        RectF rectF4 = a09Var.m;
        rectF2.set(rectF4);
        RectF rectF5 = a09Var2.m;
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
        dv8 dv8Var = (dv8) mi4Var.b;
        int i = ProfileStoriesView.t0;
        dv8Var.a(canvas, a09Var, a09Var2);
        rectF4.set(rectF2);
        rectF5.set(rectF3);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        px4 px4Var = (px4) this.a;
        lx4 lx4Var = (lx4) this.b;
        l33 l33Var = (l33) this.c;
        Executor executor = (Executor) this.d;
        CancellationSignal cancellationSignal = (CancellationSignal) this.e;
        exc.getClass();
        CredentialProviderPlayServicesImpl.Companion.getClass();
        px4Var.getClass();
        for (o33 o33Var : px4Var.a) {
        }
        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
        new t33(lx4Var.e).g(px4Var, cancellationSignal, executor, l33Var);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ky0 ky0Var = (ky0) this.a;
        boolean[] zArr = (boolean[]) this.b;
        jy0 jy0Var = (jy0) this.c;
        shc shcVar = (shc) this.d;
        hd[] hdVarArr = (hd[]) this.e;
        zArr[0] = true;
        ky0Var.h(ky0Var.x, jy0Var, true);
        shcVar.a(Boolean.TRUE);
        hdVarArr[0].dismiss();
    }
}
