// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xz8 extends pnc {
    public boolean a;
    public final /* synthetic */ fla b;

    public xz8(fla flaVar) {
        this.b = flaVar;
    }

    @Override // pnc
    public final void a(ArrayList arrayList) {
        fla flaVar = this.b;
        dl8 dl8Var = flaVar.w;
        wnc wncVar = flaVar.b;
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
        int f = f(wncVar.getCurrentPosition());
        sab sabVar = flaVar.c;
        sabVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = sabVar.h;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            xab xabVar = (xab) obj2;
            hashMap.put(Integer.valueOf(xabVar.a), xabVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            Integer num2 = (Integer) obj3;
            num2.getClass();
            xab xabVar2 = (xab) hashMap.get(num2);
            if (xabVar2 != null) {
                arrayList4.add(xabVar2);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        if (f >= 0) {
            int i4 = i(f);
            wncVar.f(0.0f, i4, i4);
        }
        gl.r(dl8Var);
        gl.e3(dl8Var, 1000L);
    }

    @Override // pnc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // pnc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // pnc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // pnc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((xab) this.b.c.h.get(i - 1)).a;
    }

    @Override // pnc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ve6.M0(2131744435, null);
        }
        if (!this.a || i != e() - 1) {
            return ((xab) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) ve6.M0(2131744456, null));
        zn2 zn2Var = new zn2(R.drawable.poll_add_plus, 0);
        zn2Var.H = 0.8f;
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // pnc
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

    @Override // pnc
    public final void b(View view, int i, int i2) {
    }
}
