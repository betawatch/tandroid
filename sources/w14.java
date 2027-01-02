// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w14 extends z79 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final /* synthetic */ d24 w;

    public w14(d24 d24Var, Context context) {
        this.w = d24Var;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.a instanceof a89;
    }

    public final int E(Object obj) {
        Integer num = (Integer) this.f.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int F(int i) {
        int indexOf;
        int i2;
        d24 d24Var = this.w;
        ArrayList arrayList = d24Var.h1;
        Object obj = this.h.get(i);
        if ("search".equals(obj) || "trend1".equals(obj) || "trend2".equals(obj)) {
            int i3 = d24Var.K1;
            if (i3 >= 0) {
                return i3;
            }
            int i4 = d24Var.J1;
            if (i4 >= 0) {
                return i4;
            }
            return 0;
        }
        if (i == 0) {
            i = 1;
        }
        if (this.d == 0) {
            int measuredWidth = d24Var.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = pm.q.x;
            }
            this.d = measuredWidth / pm.M(72.0f);
        }
        int i5 = this.r.get(i, TLObject.FLAG_31);
        if (i5 == Integer.MIN_VALUE) {
            indexOf = arrayList.size() - 1;
            i2 = d24Var.I1;
        } else {
            Object obj2 = this.e.get(i5);
            if (obj2 instanceof String) {
                return "premium".equals(obj2) ? d24Var.M1 : "recent".equals(obj2) ? d24Var.J1 : d24Var.K1;
            }
            indexOf = arrayList.indexOf((jpd) obj2);
            i2 = d24Var.I1;
        }
        return indexOf + i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G() {
        int i;
        jpd jpdVar;
        ArrayList<dsb> arrayList;
        Object obj;
        int i2;
        d24 d24Var;
        HashMap hashMap;
        int i3;
        d24 d24Var2 = this.w;
        int i4 = d24Var2.g1;
        if (d24Var2.V2) {
            return;
        }
        int measuredWidth = d24Var2.getMeasuredWidth();
        if (measuredWidth == 0) {
            measuredWidth = pm.q.x;
        }
        int M = measuredWidth / pm.M(72.0f);
        this.d = M;
        d24Var2.I0.x1(M);
        SparseArray sparseArray = this.e;
        sparseArray.clear();
        HashMap hashMap2 = this.f;
        hashMap2.clear();
        SparseIntArray sparseIntArray = this.r;
        sparseIntArray.clear();
        SparseArray sparseArray2 = this.h;
        sparseArray2.clear();
        int i5 = 0;
        this.s = 0;
        ArrayList arrayList2 = d24Var2.h1;
        int i6 = -5;
        int i7 = 0;
        boolean z = false;
        int i8 = -5;
        while (i8 < arrayList2.size()) {
            if (i8 == i6) {
                int i9 = this.s;
                this.s = i9 + 1;
                sparseArray2.put(i9, "search");
                i7++;
                d24Var = d24Var2;
                i2 = i4;
                hashMap = hashMap2;
                i = i8;
            } else {
                if (i8 == -4) {
                    ut6 e0 = ut6.e0(i4);
                    SharedPreferences sharedPreferences = rd7.w1(i4).e4;
                    ArrayList arrayList3 = e0.w0[i5];
                    if (d24Var2.q1.isEmpty()) {
                        i = i8;
                    } else {
                        int i10 = i8;
                        if (sharedPreferences.getLong("featured_hidden", 0L) != ((vzc) arrayList3.get(i5)).set.id) {
                            int i11 = this.s;
                            this.s = i11 + 1;
                            sparseArray2.put(i11, "trend1");
                            int i12 = this.s;
                            this.s = i12 + 1;
                            sparseArray2.put(i12, "trend2");
                            i7 += 2;
                            d24Var = d24Var2;
                            i2 = i4;
                            hashMap = hashMap2;
                            i = i10;
                        } else {
                            i = i10;
                        }
                    }
                    d24Var = d24Var2;
                    i2 = i4;
                } else {
                    i = i8;
                    if (i == -3) {
                        arrayList = d24Var2.o1;
                        hashMap2.put("fav", Integer.valueOf(this.s));
                        obj = "fav";
                    } else if (i == -2) {
                        arrayList = d24Var2.n1;
                        if (!arrayList.isEmpty() && !d24Var2.U2) {
                            z = true;
                        }
                        hashMap2.put("recent", Integer.valueOf(this.s));
                        obj = "recent";
                    } else {
                        if (i != -1) {
                            jpd jpdVar2 = (jpd) arrayList2.get(i);
                            ArrayList<dsb> arrayList4 = jpdVar2.documents;
                            if (!z && !d24Var2.U2) {
                                ArrayList<dsb> arrayList5 = new ArrayList<>(arrayList4);
                                arrayList5.add(0, new ssb());
                                arrayList4 = arrayList5;
                                z = true;
                            }
                            hashMap2.put(jpdVar2, Integer.valueOf(this.s));
                            ArrayList<dsb> arrayList6 = arrayList4;
                            jpdVar = jpdVar2;
                            arrayList = arrayList6;
                            obj = null;
                            i2 = i4;
                            if (i == d24Var2.i1) {
                                d24Var2.j1 = this.s;
                                if (arrayList.isEmpty()) {
                                    sparseArray.put(i7, jpdVar);
                                    int i13 = i7 + 1;
                                    sparseIntArray.put(this.s, i7);
                                    sparseArray.put(i13, jpdVar);
                                    i7 += 2;
                                    sparseIntArray.put(this.s + 1, i13);
                                    int i14 = this.s;
                                    this.s = i14 + 1;
                                    sparseArray2.put(i14, jpdVar);
                                    int i15 = this.s;
                                    this.s = i15 + 1;
                                    sparseArray2.put(i15, "group");
                                    d24Var = d24Var2;
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                d24Var = d24Var2;
                                int ceil = (int) Math.ceil(arrayList.size() / this.d);
                                int i16 = this.s;
                                if (jpdVar != null) {
                                    sparseArray2.put(i16, jpdVar);
                                } else {
                                    sparseArray2.put(i16, arrayList);
                                }
                                sparseIntArray.put(this.s, i7);
                                int i17 = 0;
                                while (i17 < arrayList.size()) {
                                    int i18 = i17 + 1;
                                    int i19 = i18 + this.s;
                                    HashMap hashMap3 = hashMap2;
                                    sparseArray2.put(i19, arrayList.get(i17));
                                    SparseArray sparseArray3 = this.n;
                                    if (jpdVar != null) {
                                        sparseArray3.put(i19, jpdVar);
                                    } else {
                                        sparseArray3.put(i19, obj);
                                    }
                                    sparseIntArray.put(i18 + this.s, (i17 / this.d) + i7 + 1);
                                    i17 = i18;
                                    hashMap2 = hashMap3;
                                }
                                hashMap = hashMap2;
                                int i20 = 0;
                                while (true) {
                                    i3 = ceil + 1;
                                    if (i20 >= i3) {
                                        break;
                                    }
                                    if (jpdVar != null) {
                                        sparseArray.put(i7 + i20, jpdVar);
                                    } else if (i == -1) {
                                        sparseArray.put(i7 + i20, "premium");
                                    } else {
                                        int i21 = i7 + i20;
                                        if (i == -2) {
                                            sparseArray.put(i21, "recent");
                                        } else {
                                            sparseArray.put(i21, "fav");
                                        }
                                    }
                                    i20++;
                                }
                                this.s = (this.d * ceil) + 1 + this.s;
                                i7 += i3;
                            }
                            d24Var = d24Var2;
                        }
                        d24Var = d24Var2;
                        i2 = i4;
                    }
                    jpdVar = null;
                    i2 = i4;
                    if (i == d24Var2.i1) {
                    }
                    if (!arrayList.isEmpty()) {
                    }
                    d24Var = d24Var2;
                }
                hashMap = hashMap2;
            }
            i8 = i + 1;
            i4 = i2;
            d24Var2 = d24Var;
            hashMap2 = hashMap;
            i5 = 0;
            i6 = -5;
        }
    }

    @Override // d89
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override // d89
    public final int d(int i) {
        if (i == 0) {
            return 4;
        }
        Object obj = this.h.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof dsb) {
            return obj instanceof ssb ? 7 : 0;
        }
        if (!(obj instanceof String)) {
            return 2;
        }
        if ("trend1".equals(obj)) {
            return 5;
        }
        return "trend2".equals(obj) ? 6 : 3;
    }

    @Override // d89
    public final void f() {
        G();
        super.f();
    }

    @Override // d89
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final void t(z89 z89Var, int i) {
        d24 d24Var = this.w;
        int i2 = d24Var.g1;
        int i3 = z89Var.f;
        View view = z89Var.a;
        SparseArray sparseArray = this.h;
        if (i3 == 0) {
            dsb dsbVar = (dsb) sparseArray.get(i);
            p0b p0bVar = (p0b) view;
            p0bVar.d(dsbVar, null, this.n.get(i), null, false, false);
            p0bVar.setRecent(d24Var.n1.contains(dsbVar));
            return;
        }
        ArrayList<dsb> arrayList = null;
        if (i3 == 1) {
            i24 i24Var = (i24) view;
            if (i != this.s) {
                i24Var.setHeight(pm.M(82.0f));
                return;
            }
            int i4 = this.r.get(i - 1, TLObject.FLAG_31);
            if (i4 == Integer.MIN_VALUE) {
                i24Var.setHeight(1);
                return;
            }
            Object obj = this.e.get(i4);
            if (obj instanceof jpd) {
                arrayList = ((jpd) obj).documents;
            } else if (obj instanceof String) {
                arrayList = "recent".equals(obj) ? d24Var.n1 : d24Var.o1;
            }
            if (arrayList == null) {
                i24Var.setHeight(1);
                return;
            } else if (arrayList.isEmpty()) {
                i24Var.setHeight(pm.M(8.0f));
                return;
            } else {
                int height = d24Var.h.getHeight() - (pm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                i24Var.setHeight(height > 0 ? height : (byte) 1);
                return;
            }
        }
        final byte b = 0;
        if (i3 != 2) {
            if (i3 == 3) {
                ((k1b) view).setIsLast(i == this.s - 1);
                return;
            } else {
                if (i3 == 5) {
                    ((n1b) view).b(md6.M0(ut6.e0(i2).v0 ? 2131750755 : 2131750756, null), R.drawable.msg_close, md6.M0(2131754894, null), 0, 0);
                    return;
                }
                return;
            }
        }
        n1b n1bVar = (n1b) view;
        n1bVar.setHeaderOnClick(null);
        if (i == d24Var.j1) {
            int i5 = (d24Var.k1 && d24Var.l1 == null) ? 0 : d24Var.l1 != null ? R.drawable.msg_mini_customize : R.drawable.msg_close;
            jlb O0 = d24Var.N1 != null ? rd7.w1(i2).O0(Long.valueOf(d24Var.N1.id)) : null;
            n1bVar.a(i5, md6.a0("CurrentGroupStickers", null, 2131751617, O0 != null ? O0.title : "Group Stickers"));
            return;
        }
        Object obj2 = sparseArray.get(i);
        if (obj2 instanceof jpd) {
            final jpd jpdVar = (jpd) obj2;
            uzc uzcVar = jpdVar.set;
            if (uzcVar != null) {
                n1bVar.a(0, uzcVar.title);
                if (jpdVar.set.creator && !d24Var.U2) {
                    n1bVar.setEdit(new View.OnClickListener(this) { // from class: u14
                        public final /* synthetic */ w14 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b2 = b;
                            jpd jpdVar2 = jpdVar;
                            w14 w14Var = this.b;
                            switch (b2) {
                                case 0:
                                    w14Var.w.x1.G2(jpdVar2.set, null, true);
                                    break;
                                default:
                                    w14Var.w.x1.G2(jpdVar2.set, null, false);
                                    break;
                            }
                        }
                    });
                }
                n1bVar.setHeaderOnClick(new View.OnClickListener(this) { // from class: u14
                    public final /* synthetic */ w14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b2 = r3;
                        jpd jpdVar2 = jpdVar;
                        w14 w14Var = this.b;
                        switch (b2) {
                            case 0:
                                w14Var.w.x1.G2(jpdVar2.set, null, true);
                                break;
                            default:
                                w14Var.w.x1.G2(jpdVar2.set, null, false);
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (obj2 == d24Var.n1) {
            n1bVar.b(md6.M0(2131745895, null), R.drawable.msg_close, md6.M0(2131751986, null), 0, 0);
        } else if (obj2 == d24Var.o1) {
            n1bVar.a(0, md6.M0(2131750764, null));
        } else if (obj2 == d24Var.p1) {
            n1bVar.a(0, md6.M0(2131746480, null));
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        d24 d24Var = this.w;
        ave aveVar = d24Var.d2;
        final byte b = 2;
        final byte b2 = 0;
        final byte b3 = 1;
        boolean z = true;
        Context context = this.c;
        View view = null;
        switch (i) {
            case 0:
                view = new v14(context, z ? 1 : 0, aveVar, b2);
                break;
            case 1:
                view = new i24(context);
                break;
            case 2:
                n1b n1bVar = new n1b(this.c, false, false, d24Var.d2, d24Var.l2);
                n1bVar.setOnIconClickListener(new sf3(this, n1bVar, (byte) 9));
                view = n1bVar;
                break;
            case 3:
                k1b k1bVar = new k1b(context);
                k1bVar.setOrientation(1);
                TextView textView = new TextView(context);
                fwe.X(textView, eve.If, null);
                s98.l(14.0f, 1, 2131749038, textView, null);
                k1bVar.addView(textView, f2i.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                k1bVar.a = textView2;
                textView2.setPadding(pm.M(17.0f), 0, pm.M(17.0f), 0);
                textView2.setGravity(17);
                vd4.x(textView2, eve.Bi, null, 1, 14.0f);
                textView2.setBackground(wue.f(eve.xi, 4.0f));
                textView2.setText(md6.M0(2131752039, null).toUpperCase());
                k1bVar.addView(textView2, f2i.t(-2, 28, 51, 17, 10, 14, 8));
                k1bVar.setAddOnClickListener(new View.OnClickListener(this) { // from class: t14
                    public final /* synthetic */ w14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b4 = b2;
                        w14 w14Var = this.b;
                        switch (b4) {
                            case 0:
                                d24 d24Var2 = w14Var.w;
                                i14 i14Var = d24Var2.x1;
                                if (i14Var != null) {
                                    i14Var.H2(d24Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                d24 d24Var3 = w14Var.w;
                                int i2 = d24Var3.g1;
                                ArrayList arrayList = ut6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    rd7.w1(i2).e4.edit().putLong("featured_hidden", ((vzc) arrayList.get(0)).set.id).commit();
                                    w14 w14Var2 = d24Var3.C0;
                                    if (w14Var2 != null) {
                                        w14Var2.q(1, 2);
                                    }
                                    d24Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = w14Var.w.c2;
                                if (eVar instanceof ku1) {
                                    ((ku1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                k1bVar.setLayoutParams(new l89(-1, -2));
                view = k1bVar;
                break;
            case 4:
                View view2 = new View(context);
                view2.setLayoutParams(new l89(-1, d24Var.f1));
                view = view2;
                break;
            case 5:
                n1b n1bVar2 = new n1b(this.c, false, false, d24Var.d2, d24Var.l2);
                n1bVar2.setOnIconClickListener(new View.OnClickListener(this) { // from class: t14
                    public final /* synthetic */ w14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b3;
                        w14 w14Var = this.b;
                        switch (b4) {
                            case 0:
                                d24 d24Var2 = w14Var.w;
                                i14 i14Var = d24Var2.x1;
                                if (i14Var != null) {
                                    i14Var.H2(d24Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                d24 d24Var3 = w14Var.w;
                                int i2 = d24Var3.g1;
                                ArrayList arrayList = ut6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    rd7.w1(i2).e4.edit().putLong("featured_hidden", ((vzc) arrayList.get(0)).set.id).commit();
                                    w14 w14Var2 = d24Var3.C0;
                                    if (w14Var2 != null) {
                                        w14Var2.q(1, 2);
                                    }
                                    d24Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = w14Var.w.c2;
                                if (eVar instanceof ku1) {
                                    ((ku1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                view = n1bVar2;
                break;
            case 6:
                b24 b24Var = new b24(d24Var, false);
                d24Var.J0 = b24Var;
                pv pvVar = new pv(d24Var, context, b24Var);
                pvVar.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
                pvVar.setClipToPadding(false);
                pvVar.i(new ah3(b));
                pvVar.setOnItemClickListener(new t(this, (byte) 26));
                pvVar.setLayoutParams(new l89(-1, pm.M(52.0f)));
                view = pvVar;
                break;
            case 7:
                FrameLayout frameLayout = new FrameLayout(context);
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                int M = pm.M(13.0f);
                int i2 = eve.yf;
                ShapeDrawable Z = eve.Z(M, eve.q1(0.12f, d24Var.x(i2)));
                bwe K = fwe.K(0.12f, i2);
                linearLayout.setBackground(Z);
                fwe.j(linearLayout, Z, K, null, aveVar);
                bai.b(linearLayout, 0.1f, 1.5f);
                linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: t14
                    public final /* synthetic */ w14 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view22) {
                        byte b4 = b;
                        w14 w14Var = this.b;
                        switch (b4) {
                            case 0:
                                d24 d24Var2 = w14Var.w;
                                i14 i14Var = d24Var2.x1;
                                if (i14Var != null) {
                                    i14Var.H2(d24Var2.N1.id);
                                    break;
                                }
                                break;
                            case 1:
                                d24 d24Var3 = w14Var.w;
                                int i22 = d24Var3.g1;
                                ArrayList arrayList = ut6.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    rd7.w1(i22).e4.edit().putLong("featured_hidden", ((vzc) arrayList.get(0)).set.id).commit();
                                    w14 w14Var2 = d24Var3.C0;
                                    if (w14Var2 != null) {
                                        w14Var2.q(1, 2);
                                    }
                                    d24Var3.X(false);
                                    break;
                                }
                                break;
                            default:
                                e eVar = w14Var.w.c2;
                                if (eVar instanceof ku1) {
                                    ((ku1) eVar).ya();
                                    break;
                                }
                                break;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.drawable.menu_sticker_add);
                fwe.s(imageView, i2, aveVar, PorterDuff.Mode.SRC_IN);
                linearLayout.addView(imageView, f2i.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                vd4.x(textView3, i2, aveVar, 1, 11.0f);
                textView3.setText(md6.M0(2131751676, null));
                linearLayout.addView(textView3, f2i.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout.addView(linearLayout, f2i.d(-1, -1.0f, jq7.D1, 8.0f, 8.0f, 8.0f, 8.0f));
                view = frameLayout;
                break;
        }
        return new k79(view);
    }
}
