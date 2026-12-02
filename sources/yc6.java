// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yc6 implements bc9, kic {
    public final /* synthetic */ ba8 a;

    public /* synthetic */ yc6(ba8 ba8Var) {
        this.a = ba8Var;
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kic
    public final Object g(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        ba8 ba8Var = this.a;
        ru ruVar = ba8Var.c;
        ArrayList arrayList = ba8Var.r;
        od6 od6Var = ((md6) view).f;
        int i5 = ba8Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= od6Var.f.size()) {
                break;
            }
            nd6 nd6Var = (nd6) od6Var.f.get(i7);
            long j = nd6Var.g;
            if (j > 0 && currentTime - nd6Var.d <= yj5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(nd6Var.a));
            }
            i7++;
        }
        xd6 xd6Var = ba8Var.Q;
        long m = xd6Var != null ? xd6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            nd6 nd6Var2 = (nd6) arrayList.get(i8);
            if (nd6Var2.b || !nd6Var2.e || nd6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(nd6Var2.a)) || (ba8Var.x == od6Var.b && (i4 = ba8Var.y) != 0 && nd6Var2.a >= i4)) {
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
                nd6 nd6Var3 = (nd6) arrayList.get(i6);
                if (nd6Var3.b || !nd6Var3.e || nd6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(nd6Var3.a))) {
                        i2 = nd6Var3.a;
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
        ba8Var.x = od6Var.b;
        ba8Var.y = i2;
        ba8Var.E = true;
        xc9 itemAnimator = ruVar.getItemAnimator();
        ruVar.setItemAnimator(null);
        ba8Var.d.h1(i9, ruVar.getHeight() / 2, true);
        ba8Var.e.g(i9);
        ruVar.setItemAnimator(itemAnimator);
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
