// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wk6 implements qm9, svc {
    public final /* synthetic */ mk8 a;

    public /* synthetic */ wk6(mk8 mk8Var) {
        this.a = mk8Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        mk8 mk8Var = this.a;
        ev evVar = mk8Var.c;
        ArrayList arrayList = mk8Var.r;
        nl6 nl6Var = ((ll6) view).f;
        int i5 = mk8Var.R;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= nl6Var.f.size()) {
                break;
            }
            ml6 ml6Var = (ml6) nl6Var.f.get(i7);
            long j = ml6Var.g;
            if (j > 0 && currentTime - ml6Var.d <= ir5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(ml6Var.a));
            }
            i7++;
        }
        wl6 wl6Var = mk8Var.T;
        long m = wl6Var != null ? wl6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            ml6 ml6Var2 = (ml6) arrayList.get(i8);
            if (ml6Var2.b || !ml6Var2.e || ml6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(ml6Var2.a)) || (mk8Var.x == nl6Var.b && (i4 = mk8Var.y) != 0 && ml6Var2.a >= i4)) {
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
                ml6 ml6Var3 = (ml6) arrayList.get(i6);
                if (ml6Var3.b || !ml6Var3.e || ml6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(ml6Var3.a))) {
                        i2 = ml6Var3.a;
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
        mk8Var.x = nl6Var.b;
        mk8Var.y = i2;
        mk8Var.H = true;
        ln9 itemAnimator = evVar.getItemAnimator();
        evVar.setItemAnimator(null);
        mk8Var.d.h1(i9, evVar.getHeight() / 2, true);
        mk8Var.e.g(i9);
        evVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // svc
    public final Object i(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
