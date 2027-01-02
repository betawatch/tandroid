// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xr implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public xr(ut6 ut6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = ut6Var;
        this.c = arrayList;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VisionClearcutLogger visionClearcutLogger;
        int i = 0;
        switch (this.a) {
            case 0:
                ((TextView) this.c).setTypeface((Typeface) this.d, this.b);
                return;
            case 1:
                up2 up2Var = (up2) this.d;
                int i2 = this.b;
                Object obj = ((v9) this.c).a;
                String str = (String) up2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    z9 z9Var = (z9) up2Var.e.get(str);
                    if (z9Var == null) {
                        up2Var.g.remove(str);
                        up2Var.f.put(str, obj);
                        return;
                    } else {
                        u9 u9Var = z9Var.a;
                        if (up2Var.d.remove(str)) {
                            u9Var.H(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((up2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((ae2) arrayList.get(i)).a.n(this.b);
                    i++;
                }
                pm.h3(new hh6((Object) this, (Object) arrayList, (byte) 27));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((n57) arrayList2.get(i)).W0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    sc4.I(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (cfh) this.c);
                return;
            default:
                ypg ypgVar = (ypg) this.c;
                kx6 kx6Var = (kx6) this.d;
                int i3 = this.b;
                synchronized (ypgVar.d) {
                    ypgVar.U(kx6Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ xr(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ xr(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
