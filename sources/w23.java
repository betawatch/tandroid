// default package

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w23 extends kn9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ z23 x;

    public w23(z23 z23Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = z23Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                v23 v23Var = (v23) arrayList.get(i);
                String upperCase = v23Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(v23Var);
            }
        } else {
            try {
                InputStream open = a.b.getResources().getAssets().open("countries.txt");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    String[] split = readLine.split(";");
                    v23 v23Var2 = new v23();
                    v23Var2.a = split[2];
                    v23Var2.c = split[0];
                    String str = split[1];
                    v23Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = v23Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(v23Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(oo6.D0().y != null ? oo6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new fq0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new gq0(waVar, (byte) 2));
        }
    }

    @Override // xm9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // kn9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // kn9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // kn9
    public final int R() {
        return this.w.size();
    }

    @Override // kn9
    public final View T(int i, View view) {
        return null;
    }

    @Override // kn9
    public final boolean V(int i, int i2, qo9 qo9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        if (qo9Var.f == 0) {
            v23 v23Var = (v23) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            wod wodVar = (wod) qo9Var.a;
            String str = null;
            CharSequence m = o24.m(z23.i0(v23Var), wodVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + v23Var.c;
            }
            wodVar.c(m, str, false, false);
        }
    }

    @Override // kn9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final v23 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (v23) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View h0;
        Context context = this.r;
        if (i != 0) {
            h0 = new wv3(context, null);
            h0.setPadding(an.M(24.0f), an.M(8.0f), an.M(24.0f), an.M(8.0f));
        } else {
            h0 = z23.h0(context);
        }
        return new zm9(h0);
    }
}
