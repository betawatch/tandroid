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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y03 extends zf9 {
    public final Context r;
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final /* synthetic */ b13 x;

    public y03(b13 b13Var, Context context, ArrayList arrayList, boolean z) {
        Comparator waVar;
        this.x = b13Var;
        this.r = context;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                x03 x03Var = (x03) arrayList.get(i);
                String upperCase = x03Var.a.substring(0, 1).toUpperCase();
                ArrayList arrayList2 = (ArrayList) this.s.get(upperCase);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    this.s.put(upperCase, arrayList2);
                    this.w.add(upperCase);
                }
                arrayList2.add(x03Var);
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
                    x03 x03Var2 = new x03();
                    x03Var2.a = split[2];
                    x03Var2.c = split[0];
                    String str = split[1];
                    x03Var2.d = str;
                    if (!str.equals("FT") || !z) {
                        String upperCase2 = x03Var2.a.substring(0, 1).toUpperCase();
                        ArrayList arrayList3 = (ArrayList) this.s.get(upperCase2);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            this.s.put(upperCase2, arrayList3);
                            this.w.add(upperCase2);
                        }
                        arrayList3.add(x03Var2);
                    }
                }
                bufferedReader.close();
                open.close();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Collator collator = Collator.getInstance(ii6.D0().y != null ? ii6.D0().y : Locale.getDefault());
            Objects.requireNonNull(collator);
            waVar = new to0(collator, (byte) 0);
        } else {
            waVar = new wa((byte) 9);
        }
        Collections.sort(this.w, waVar);
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            Collections.sort((ArrayList) it.next(), new uo0(waVar, (byte) 2));
        }
    }

    @Override // mf9
    public final String F(int i) {
        int S = S(i);
        ArrayList arrayList = this.w;
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        return (String) arrayList.get(S);
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    @Override // zf9
    public final int M(int i) {
        ArrayList arrayList = this.w;
        int size = ((ArrayList) this.s.get(arrayList.get(i))).size();
        return i != arrayList.size() + (-1) ? size + 1 : size;
    }

    @Override // zf9
    public final int P(int i, int i2) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size() ? 0 : 1;
    }

    @Override // zf9
    public final int R() {
        return this.w.size();
    }

    @Override // zf9
    public final View T(int i, View view) {
        return null;
    }

    @Override // zf9
    public final boolean V(int i, int i2, fh9 fh9Var) {
        return i2 < ((ArrayList) this.s.get(this.w.get(i))).size();
    }

    @Override // zf9
    public final void W(int i, int i2, fh9 fh9Var) {
        if (fh9Var.f == 0) {
            x03 x03Var = (x03) ((ArrayList) this.s.get(this.w.get(i))).get(i2);
            wwb wwbVar = (wwb) fh9Var.a;
            String str = null;
            CharSequence m = ry3.m(b13.b0(x03Var), wwbVar.getTextView().getPaint().getFontMetricsInt(), false, null, 0);
            if (this.x.h) {
                str = "+" + x03Var.c;
            }
            wwbVar.c(m, str, false, false);
        }
    }

    @Override // zf9
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final x03 O(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.w;
            if (i < arrayList.size()) {
                ArrayList arrayList2 = (ArrayList) this.s.get(arrayList.get(i));
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    return (x03) arrayList2.get(i2);
                }
            }
        }
        return null;
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View a0;
        Context context = this.r;
        if (i != 0) {
            a0 = new hs3(context, null);
            a0.setPadding(bm.M(24.0f), bm.M(8.0f), bm.M(24.0f), bm.M(8.0f));
        } else {
            a0 = b13.a0(context);
        }
        return new of9(a0);
    }
}
