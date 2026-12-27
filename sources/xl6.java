// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xl6 implements en9, yfe {
    public final /* synthetic */ tk8 a;

    public /* synthetic */ xl6(tk8 tk8Var) {
        this.a = tk8Var;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        tk8 tk8Var = this.a;
        cw cwVar = tk8Var.c;
        ArrayList arrayList = tk8Var.r;
        nm6 nm6Var = ((lm6) view).f;
        int i5 = tk8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= nm6Var.f.size()) {
                break;
            }
            mm6 mm6Var = (mm6) nm6Var.f.get(i7);
            long j = mm6Var.g;
            if (j > 0 && currentTime - mm6Var.d <= es5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(mm6Var.a));
            }
            i7++;
        }
        wm6 wm6Var = tk8Var.T;
        long m = wm6Var != null ? wm6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            mm6 mm6Var2 = (mm6) arrayList.get(i8);
            if (mm6Var2.b || !mm6Var2.e || mm6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(mm6Var2.a)) || (tk8Var.x == nm6Var.b && (i4 = tk8Var.y) != 0 && mm6Var2.a >= i4)) {
                    i9++;
                }
            }
            i8++;
        }
        if (i3 < 0) {
            int i10 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                mm6 mm6Var3 = (mm6) arrayList.get(i6);
                if (mm6Var3.b || !mm6Var3.e || mm6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(mm6Var3.a))) {
                        i2 = mm6Var3.a;
                        break;
                    }
                    i10++;
                }
                i6++;
            }
            i9 = i10;
        } else {
            i2 = i3;
        }
        if (i2 < 0) {
            return;
        }
        tk8Var.x = nm6Var.b;
        tk8Var.y = i2;
        tk8Var.H = true;
        zn9 itemAnimator = cwVar.getItemAnimator();
        cwVar.setItemAnimator(null);
        tk8Var.d.h1(i9, cwVar.getHeight() / 2, true);
        tk8Var.e.g(i9);
        cwVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yfe
    public final Object h(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
