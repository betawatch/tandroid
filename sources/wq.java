// default package

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public wq(sw6 sw6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = sw6Var;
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
                as2 as2Var = (as2) this.d;
                int i2 = this.b;
                Object obj = ((ng9) this.c).b;
                String str = (String) as2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    w9 w9Var = (w9) as2Var.e.get(str);
                    if (w9Var == null) {
                        as2Var.g.remove(str);
                        as2Var.f.put(str, obj);
                        return;
                    } else {
                        s9 s9Var = w9Var.a;
                        if (as2Var.d.remove(str)) {
                            s9Var.k(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                ((as2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((dg2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                pl.e3(new kq6((Object) this, (Object) arrayList, (byte) 12));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((e97) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    ze4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (vee) this.c);
                return;
            default:
                qpd qpdVar = (qpd) this.c;
                l07 l07Var = (l07) this.d;
                int i3 = this.b;
                synchronized (qpdVar.d) {
                    qpdVar.U(l07Var, i3);
                }
                return;
        }
    }

    public /* synthetic */ wq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ wq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
