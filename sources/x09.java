// default package

import j$.time.LocalDate;
import j$.time.Period;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class x09 {
    public final int a;
    public boolean b;
    public z09 c;
    public final boolean[] g;
    public boolean i;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList j = new ArrayList();

    public x09(int i, int i2) {
        boolean[] zArr = new boolean[2];
        this.g = zArr;
        this.a = i2;
        if (i2 <= 0) {
            zArr[0] = true;
        } else {
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            String valueOf = String.valueOf(i2);
            for (int i3 = 0; i3 < valueOf.length(); i3++) {
                int charAt = valueOf.charAt(i3) - '0';
                if (charAt >= 0 && charAt <= 9) {
                    arrayList.add(Integer.valueOf(charAt));
                    hashSet.add(Integer.valueOf(charAt));
                }
            }
            h8c h8cVar = new h8c();
            String[] strArr = a19.s;
            h8cVar.short_name = "FestiveFontEmoji";
            sy6.e0(i).n0(h8cVar, 0, false, false, new bg7((Object) this, (Object) hashSet, (Object) arrayList, (byte) 6));
        }
        String str = a19.s[Utilities.b.nextInt(3)];
        h8c h8cVar2 = new h8c();
        h8cVar2.short_name = "EmojiAnimations";
        sy6.e0(i).n0(h8cVar2, 0, false, false, new aa5((Object) this, (Object) str, (byte) 27));
    }

    public static x09 c(int i, rzc rzcVar, x09 x09Var) {
        gqb gqbVar;
        if (!crh.e(2) || !ml0.e(rzcVar)) {
            if (x09Var == null) {
                return null;
            }
            x09Var.b(false);
            return null;
        }
        int years = (rzcVar == null || (gqbVar = rzcVar.birthday) == null || (gqbVar.flags & 1) == 0) ? 0 : Period.between(LocalDate.of(gqbVar.year, gqbVar.month, gqbVar.day), LocalDate.now()).getYears();
        if (x09Var != null) {
            if (x09Var.a == years) {
                return x09Var;
            }
            x09Var.b(false);
        }
        return new x09(i, years);
    }

    public final void a() {
        if (this.b || this.f.size() < this.e.size()) {
            return;
        }
        boolean[] zArr = this.g;
        int i = 0;
        if (zArr[0] && zArr[1]) {
            this.b = true;
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
            arrayList.clear();
        }
    }

    public final void b(boolean z) {
        if (!z && !this.j.isEmpty()) {
            this.i = true;
            return;
        }
        this.h.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.e;
            if (i >= arrayList.size()) {
                arrayList.clear();
                return;
            } else {
                ((z09) arrayList.get(i)).J();
                i++;
            }
        }
    }
}
