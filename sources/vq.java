// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public vq(hw6 hw6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = hw6Var;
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
                zr2 zr2Var = (zr2) this.d;
                int i2 = this.b;
                Object obj = ((s9) this.c).a;
                String str = (String) zr2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    w9 w9Var = (w9) zr2Var.e.get(str);
                    if (w9Var == null) {
                        zr2Var.g.remove(str);
                        zr2Var.f.put(str, obj);
                        return;
                    } else {
                        r9 r9Var = w9Var.a;
                        if (zr2Var.d.remove(str)) {
                            r9Var.h(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((zr2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((dg2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                ol.d3(new mr6((Object) this, (Object) arrayList, (byte) 10));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((t87) arrayList2.get(i)).S0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    qe4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (gde) this.c);
                return;
            default:
                bod bodVar = (bod) this.c;
                a07 a07Var = (a07) this.d;
                int i3 = this.b;
                synchronized (bodVar.d) {
                    bodVar.U(a07Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ vq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ vq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
