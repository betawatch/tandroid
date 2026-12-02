// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yz8 extends tnc {
    public boolean a;
    public final /* synthetic */ fla b;

    public yz8(fla flaVar) {
        this.b = flaVar;
    }

    @Override // tnc
    public final void a(ArrayList arrayList) {
        fla flaVar = this.b;
        bj8 bj8Var = flaVar.w;
        aoc aocVar = flaVar.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2 && intValue != 0) {
                arrayList2.add(num);
            }
        }
        int f = f(aocVar.getCurrentPosition());
        tab tabVar = flaVar.c;
        tabVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = tabVar.h;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            yab yabVar = (yab) obj2;
            hashMap.put(Integer.valueOf(yabVar.a), yabVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            Integer num2 = (Integer) obj3;
            num2.getClass();
            yab yabVar2 = (yab) hashMap.get(num2);
            if (yabVar2 != null) {
                arrayList4.add(yabVar2);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        if (f >= 0) {
            int i4 = i(f);
            aocVar.f(0.0f, i4, i4);
        }
        gl.r(bj8Var);
        gl.e3(bj8Var, 1000L);
    }

    @Override // tnc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // tnc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // tnc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // tnc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((yab) this.b.c.h.get(i - 1)).a;
    }

    @Override // tnc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ue6.M0(2131744430, null);
        }
        if (!this.a || i != e() - 1) {
            return ((yab) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) ue6.M0(2131744451, null));
        zn2 zn2Var = new zn2(R.drawable.poll_add_plus, 0);
        zn2Var.H = 0.8f;
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // tnc
    public final int h(int i) {
        if (this.a && i == e() - 1) {
            return -1;
        }
        return i;
    }

    public final int i(int i) {
        if (i == 0) {
            return 0;
        }
        int c = this.b.c.c(i);
        if (c == -1) {
            return -1;
        }
        return c + 1;
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
    }
}
