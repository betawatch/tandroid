// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z14 extends z79 {
    public boolean H;
    public int P;
    public int Q;
    public String R;
    public final /* synthetic */ d24 U;
    public final e14 c;
    public long d;
    public uzc e;
    public ArrayList f;
    public final Context h;
    public int y;
    public final SparseArray n = new SparseArray();
    public final SparseArray r = new SparseArray();
    public final SparseArray s = new SparseArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseArray x = new SparseArray();
    public ArrayList I = new ArrayList();
    public HashMap J = new HashMap();
    public HashMap K = new HashMap();
    public HashMap L = new HashMap();
    public ArrayList M = new ArrayList();
    public ArrayList N = new ArrayList();
    public ArrayList O = new ArrayList();
    public final y14 S = new y14(this);
    public int T = -1;

    public z14(d24 d24Var, Context context) {
        this.U = d24Var;
        this.h = context;
        e14 e14Var = new e14(context, d24Var.g1, new i82(this, (byte) 26), new ur3(this, (byte) 8), d24Var.d2);
        this.c = e14Var;
        e14Var.setPadding(pm.M(10.0f), 0, pm.M(10.0f), pm.M(5.0f));
        e14Var.setClipToPadding(false);
        e14Var.j3.r = false;
        e14Var.setNestedScrollingEnabled(false);
        e14Var.setDrawSelection(false);
        e14Var.setOnTouchListener(new f14(this, (byte) 2));
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 7;
    }

    @Override // d89
    public final int b() {
        int i = this.y;
        if (i != 1) {
            return i + 1;
        }
        return 2;
    }

    @Override // d89
    public final int d(int i) {
        if (this.d != 0 && i == b() - 1) {
            return 8;
        }
        if (i == this.T) {
            return 7;
        }
        if (i == 0) {
            return 4;
        }
        if (i == 1 && this.y == 1) {
            return 5;
        }
        Object obj = this.r.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof dsb) {
            return 0;
        }
        return obj instanceof vzc ? 3 : 2;
    }

    @Override // d89
    public final void f() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        d24 d24Var = this.U;
        int i5 = d24Var.g1;
        w14 w14Var = d24Var.C0;
        this.T = -1;
        SparseArray sparseArray = this.n;
        sparseArray.clear();
        SparseIntArray sparseIntArray = this.w;
        sparseIntArray.clear();
        SparseArray sparseArray2 = this.r;
        sparseArray2.clear();
        SparseArray sparseArray3 = this.x;
        sparseArray3.clear();
        this.y = 0;
        int size = this.K.size() + this.I.size();
        this.c.j3.O(false);
        long j = this.d;
        String str = "";
        SparseArray sparseArray4 = this.s;
        if (j != 0) {
            ArrayList arrayList = this.f;
            int i6 = this.y;
            this.y = i6 + 1;
            sparseArray2.put(i6, "search");
            if (size > 0) {
                int i7 = this.y;
                this.y = i7 + 1;
                this.T = i7;
                sparseArray2.put(i7, "packs");
                int i8 = this.y;
                this.y = i8 + 1;
                sparseArray2.put(i8, md6.G(this.e.count, "Stickers", new Object[0]));
                i4 = 3;
            } else {
                i4 = 1;
            }
            String str2 = (String) this.L.get(arrayList);
            if (str2 != null && !"".equals(str2)) {
                sparseArray3.put(this.y, str2);
            }
            int size2 = arrayList.size();
            int i9 = 0;
            int i10 = 0;
            while (i9 < size2) {
                int i11 = this.y + i10;
                int i12 = (i10 / w14Var.d) + i4;
                dsb dsbVar = (dsb) arrayList.get(i9);
                sparseArray2.put(i11, dsbVar);
                ArrayList arrayList2 = arrayList;
                int i13 = i9;
                jpd q0 = ut6.e0(i5).q0(ut6.s0(dsbVar));
                if (q0 != null) {
                    sparseArray4.put(i11, q0);
                }
                sparseIntArray.put(i11, i12);
                i10++;
                i9 = i13 + 1;
                arrayList = arrayList2;
            }
            int ceil = (int) Math.ceil(i10 / w14Var.d);
            for (int i14 = 0; i14 < ceil; i14++) {
                sparseArray.put(i4 + i14, Integer.valueOf(i10));
            }
            this.y = (ceil * w14Var.d) + this.y;
        } else {
            boolean isEmpty = this.M.isEmpty();
            ArrayList arrayList3 = this.O;
            boolean z3 = (arrayList3 == null || arrayList3.isEmpty()) ? false : true;
            int i15 = this.y;
            this.y = i15 + 1;
            sparseArray2.put(i15, "search");
            if (size > 0) {
                int i16 = this.y;
                this.y = i16 + 1;
                this.T = i16;
                sparseArray2.put(i16, "packs");
                i = 2;
            } else {
                i = 1;
            }
            if (isEmpty) {
                i2 = i5;
                z = isEmpty;
                z2 = z3;
                i3 = size;
            } else {
                int i17 = this.y;
                this.y = i17 + 1;
                sparseArray2.put(i17, md6.M0(2131744257, null));
                int i18 = i + 1;
                int size3 = this.M.size();
                int i19 = 0;
                int i20 = 0;
                while (true) {
                    i2 = i5;
                    if (i20 >= size3) {
                        break;
                    }
                    ArrayList arrayList4 = (ArrayList) this.M.get(i20);
                    boolean z4 = isEmpty;
                    String str3 = (String) this.L.get(arrayList4);
                    if (str3 != null && !str.equals(str3)) {
                        sparseArray3.put(this.y + i19, str3);
                        str = str3;
                    }
                    int size4 = arrayList4.size();
                    boolean z5 = z3;
                    int i21 = 0;
                    while (i21 < size4) {
                        int i22 = size4;
                        int i23 = this.y + i19;
                        int i24 = size;
                        int i25 = (i19 / w14Var.d) + i18;
                        ArrayList arrayList5 = arrayList4;
                        dsb dsbVar2 = (dsb) arrayList4.get(i21);
                        sparseArray2.put(i23, dsbVar2);
                        String str4 = str;
                        int i26 = i18;
                        jpd q02 = ut6.e0(i2).q0(ut6.s0(dsbVar2));
                        if (q02 != null) {
                            sparseArray4.put(i23, q02);
                        }
                        sparseIntArray.put(i23, i25);
                        i19++;
                        i21++;
                        size4 = i22;
                        size = i24;
                        arrayList4 = arrayList5;
                        i18 = i26;
                        str = str4;
                    }
                    i20++;
                    i5 = i2;
                    isEmpty = z4;
                    z3 = z5;
                }
                z = isEmpty;
                z2 = z3;
                i3 = size;
                int i27 = i18;
                int ceil2 = (int) Math.ceil(i19 / w14Var.d);
                for (int i28 = 0; i28 < ceil2; i28++) {
                    sparseArray.put(i27 + i28, Integer.valueOf(i19));
                }
                this.y = (w14Var.d * ceil2) + this.y;
                i = i27 + ceil2;
            }
            if (z2) {
                int i29 = this.y;
                this.y = i29 + 1;
                sparseArray2.put(i29, md6.M0(2131744258, null));
                int i30 = i + 1;
                String str5 = (String) this.L.get(this.O);
                if (str5 != null) {
                    sparseArray3.put(this.y, str5);
                }
                int size5 = this.O.size();
                int i31 = 0;
                for (int i32 = 0; i32 < size5; i32++) {
                    int i33 = this.y + i31;
                    int i34 = (i31 / w14Var.d) + i30;
                    dsb dsbVar3 = (dsb) this.O.get(i32);
                    sparseArray2.put(i33, dsbVar3);
                    jpd q03 = ut6.e0(i2).q0(ut6.s0(dsbVar3));
                    if (q03 != null) {
                        sparseArray4.put(i33, q03);
                    }
                    sparseIntArray.put(i33, i34);
                    i31++;
                }
                int ceil3 = (int) Math.ceil(i31 / w14Var.d);
                for (int i35 = 0; i35 < ceil3; i35++) {
                    sparseArray.put(i30 + i35, Integer.valueOf(i31));
                }
                this.y = (ceil3 * w14Var.d) + this.y;
            }
            if (z && !z2 && i3 == 0) {
                this.y = 1;
            }
        }
        super.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r8 != 0) goto L23;
     */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        d24 d24Var = this.U;
        LongSparseArray longSparseArray = d24Var.D1;
        LongSparseArray longSparseArray2 = d24Var.C1;
        int i2 = z89Var.f;
        View view = z89Var.a;
        SparseArray sparseArray = this.r;
        boolean z = true;
        z = true;
        if (i2 == 0) {
            dsb dsbVar = (dsb) sparseArray.get(i);
            p0b p0bVar = (p0b) view;
            p0bVar.d(dsbVar, null, this.s.get(i), (String) this.x.get(i), false, false);
            if (!d24Var.n1.contains(dsbVar) && !d24Var.o1.contains(dsbVar)) {
                z = false;
            }
            p0bVar.setRecent(z);
            return;
        }
        Integer num = null;
        if (i2 == 1) {
            i24 i24Var = (i24) view;
            if (i != this.y) {
                i24Var.setHeight(pm.M(82.0f));
                return;
            }
            int i3 = this.w.get(i - 1, TLObject.FLAG_31);
            if (i3 == Integer.MIN_VALUE) {
                i24Var.setHeight(1);
                return;
            }
            Object obj = this.n.get(i3);
            if (obj instanceof jpd) {
                num = Integer.valueOf(((jpd) obj).documents.size());
            } else if (obj instanceof Integer) {
                num = (Integer) obj;
            }
            if (num == null) {
                i24Var.setHeight(1);
                return;
            } else if (num.intValue() == 0) {
                i24Var.setHeight(pm.M(8.0f));
                return;
            } else {
                int height = d24Var.h.getHeight() - (pm.M(82.0f) * ((int) Math.ceil(num.intValue() / d24Var.C0.d)));
                i24Var.setHeight(height > 0 ? height : 1);
                return;
            }
        }
        if (i2 == 2) {
            n1b n1bVar = (n1b) view;
            Object obj2 = sparseArray.get(i);
            if (!(obj2 instanceof jpd)) {
                if (obj2 instanceof String) {
                    n1bVar.a(0, (String) obj2);
                    n1bVar.c(0, null);
                    return;
                }
                return;
            }
            jpd jpdVar = (jpd) obj2;
            if (!TextUtils.isEmpty(this.R) && this.J.containsKey(jpdVar)) {
                uzc uzcVar = jpdVar.set;
                if (uzcVar != null) {
                    n1bVar.a(0, uzcVar.title);
                }
                n1bVar.c(this.R.length(), jpdVar.set.short_name);
                return;
            }
            Integer num2 = (Integer) this.K.get(jpdVar);
            uzc uzcVar2 = jpdVar.set;
            if (uzcVar2 != null && num2 != null) {
                n1bVar.b(uzcVar2.title, 0, null, num2.intValue(), !TextUtils.isEmpty(this.R) ? this.R.length() : 0);
            }
            n1bVar.c(0, null);
            return;
        }
        if (i2 == 3) {
            vzc vzcVar = (vzc) sparseArray.get(i);
            f94 f94Var = (f94) view;
            boolean z2 = longSparseArray2.indexOfKey(vzcVar.set.id) >= 0;
            char c = longSparseArray.indexOfKey(vzcVar.set.id) < 0 ? (char) 0 : (char) 1;
            if (z2) {
                if (f94Var.r) {
                    longSparseArray2.remove(vzcVar.set.id);
                    z2 = false;
                }
                if (c != 0 && !f94Var.r) {
                    longSparseArray.remove(vzcVar.set.id);
                }
            }
            f94Var.b(z2, false);
            int C1 = TextUtils.isEmpty(this.R) ? -1 : pm.C1(vzcVar.set.title, this.R);
            if (C1 >= 0) {
                f94Var.c(vzcVar, false, false, C1, this.R.length(), false);
                return;
            }
            f94Var.c(vzcVar, false, false, 0, 0, false);
            if (TextUtils.isEmpty(this.R) || pm.C1(vzcVar.set.short_name, this.R) != 0) {
                return;
            }
            f94Var.d(this.R.length(), vzcVar.set.short_name);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        d24 d24Var = this.U;
        ave aveVar = d24Var.d2;
        boolean z = true;
        char c = 1;
        Context context = this.h;
        View view = null;
        switch (i) {
            case 0:
                view = new v14(context, z, aveVar, c == true ? 1 : 0);
                break;
            case 1:
                view = new i24(context);
                break;
            case 2:
                view = new n1b(this.h, false, false, d24Var.d2, d24Var.l2);
                break;
            case 3:
                f94 f94Var = new f94(17, d24Var.d2, this.h, false, true);
                f94Var.setAddOnClickListener(new af3(this, (byte) 10));
                view = f94Var;
                break;
            case 4:
                view = new View(context);
                view.setLayoutParams(new l89(-1, d24Var.f1));
                break;
            case 5:
                ke keVar = new ke((byte) 20, context, this);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.stickers_empty);
                int i2 = eve.xf;
                fwe.s(imageView, i2, aveVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTranslationY(-pm.M(24.0f));
                keVar.addView(imageView, f2i.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 28.0f));
                TextView textView = new TextView(context);
                vd4.v(16.0f, 2131747685, 1, textView, null);
                fwe.X(textView, i2, aveVar);
                keVar.addView(textView, f2i.d(-2, -2.0f, 17, 0.0f, 42.0f, 0.0f, 9.0f));
                keVar.setLayoutParams(new l89(-1, -2));
                view = keVar;
                break;
            case 7:
                l89 l89Var = new l89(-1, pm.M(79.0f));
                view = this.c;
                view.setLayoutParams(l89Var);
                break;
            case 8:
                view = new View(d24Var.getContext());
                view.setLayoutParams(new l89(-1, pm.M(68.0f)));
                break;
        }
        return new k79(view);
    }
}
