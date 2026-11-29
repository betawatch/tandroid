// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xa6 implements j99, lfc {
    public final /* synthetic */ k78 a;

    public /* synthetic */ xa6(k78 k78Var) {
        this.a = k78Var;
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        int i2;
        int i3;
        int i4;
        k78 k78Var = this.a;
        fv fvVar = k78Var.c;
        ArrayList arrayList = k78Var.r;
        nb6 nb6Var = ((lb6) view).f;
        int i5 = k78Var.O;
        int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
        HashSet hashSet = new HashSet();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= nb6Var.f.size()) {
                break;
            }
            mb6 mb6Var = (mb6) nb6Var.f.get(i7);
            long j = mb6Var.g;
            if (j > 0 && currentTime - mb6Var.d <= xh5.b(i5, (int) j, 0)) {
                hashSet.add(Integer.valueOf(mb6Var.a));
            }
            i7++;
        }
        wb6 wb6Var = k78Var.Q;
        long m = wb6Var != null ? wb6Var.m() : 0L;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i2 = -1;
            if (i8 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            mb6 mb6Var2 = (mb6) arrayList.get(i8);
            if (mb6Var2.b || !mb6Var2.e || mb6Var2.g >= m) {
                if (!hashSet.contains(Integer.valueOf(mb6Var2.a)) || (k78Var.x == nb6Var.b && (i4 = k78Var.y) != 0 && mb6Var2.a >= i4)) {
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
                mb6 mb6Var3 = (mb6) arrayList.get(i6);
                if (mb6Var3.b || !mb6Var3.e || mb6Var3.g >= m) {
                    if (hashSet.contains(Integer.valueOf(mb6Var3.a))) {
                        i2 = mb6Var3.a;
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
        k78Var.x = nb6Var.b;
        k78Var.y = i2;
        k78Var.E = true;
        fa9 itemAnimator = fvVar.getItemAnimator();
        fvVar.setItemAnimator(null);
        k78Var.d.h1(i9, fvVar.getHeight() / 2, true);
        k78Var.e.g(i9);
        fvVar.setItemAnimator(itemAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lfc
    public final Object i(Integer num, Object obj) {
        return this.a.f((Long) obj);
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
