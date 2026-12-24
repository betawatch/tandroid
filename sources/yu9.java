// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yu9 extends k11 {
    public static final /* synthetic */ int i2 = 0;
    public final String R1;
    public final xu9 S1;
    public final HorizontalScrollView T1;
    public final gu9 U1;
    public final gu9 V1;
    public final gu9 W1;
    public final gu9 X1;
    public final vcb Y1;
    public boolean Z1;
    public cbb a2;
    public tab b2;
    public ga2 c2;
    public gr1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu9(final Context context, String str, final xu9 xu9Var) {
        super(2, (h8c) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.e2 = new HashSet();
        this.D1 = cn.M(12.0f);
        E();
        this.R1 = str;
        this.S1 = xu9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cn.M(11.0f), cn.M(6.0f), cn.M(11.0f), cn.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        gu9 gu9Var = new gu9(context, this.K0);
        this.U1 = gu9Var;
        gu9Var.setSorting(xu9Var.d.r);
        linearLayout.addView(gu9Var, mgf.t(-2, -2, 16, 0, 0, 6, 0));
        gu9Var.setOnClickListener(new s69(this, xu9Var, (byte) 7));
        gu9 gu9Var2 = new gu9(context, this.K0);
        this.V1 = gu9Var2;
        gu9Var2.setValue(xo6.M0(2131750268, null));
        linearLayout.addView(gu9Var2, mgf.t(-2, -2, 16, 0, 0, 6, 0));
        gu9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wu9
            public final /* synthetic */ yu9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final xu9 xu9Var2 = xu9Var;
                yu9 yu9Var = this.b;
                switch (b3) {
                    case 0:
                        pu9 pu9Var = xu9Var2.d;
                        if (!pu9Var.h.isEmpty()) {
                            final g76 g76Var = new g76(yu9Var.c, yu9Var.K0, yu9Var.V1, false, true, false);
                            g76Var.t = false;
                            g76Var.q0 = true;
                            g76Var.d0(0.0f, cn.M(-8.0f));
                            g76Var.i0 = true;
                            g76Var.p = new yq1(g76Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pu9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i = yu9Var.a;
                            Context context2 = context;
                            ea4 ea4Var = new ea4(context2, i, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var2 = xu9Var3.d;
                                            boolean isEmpty = pu9Var2.l.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var2.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var2.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var3 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var3.m.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    int i3 = 0;
                                    g76 g76Var2 = g76Var;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var2 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var2.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var2.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = pu9Var2.h;
                                                    int size = arrayList2.size();
                                                    while (i3 < size) {
                                                        Object obj3 = arrayList2.get(i3);
                                                        i3++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var2.r();
                                            g76Var2.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var3 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var3.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = pu9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i3 < size2) {
                                                        Object obj4 = arrayList3.get(i3);
                                                        i3++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var3.r();
                                            g76Var2.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i3 < size3) {
                                                        Object obj5 = arrayList4.get(i3);
                                                        i3++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var2.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 1);
                            ea4Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var = new t04(context2, yu9Var.K0);
                            t04Var.setTextSize(1, 16.0f);
                            t04Var.setInputType(573441);
                            t04Var.setRawInputType(573441);
                            n9c.D(t04Var, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var, 30, l8c.A6, yu9Var.K0);
                            t04Var.setCursorSize(cn.M(19.0f));
                            t04Var.setCursorWidth(1.5f);
                            t04Var.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var, l8c.y8, yu9Var.K0);
                            t04Var.setBackground(null);
                            frameLayout.addView(t04Var, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var.addTextChangedListener(new h10(strArr, ea4Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g76Var.r(frameLayout, mgf.o(-1, 44));
                                g76Var.k();
                            }
                            if (!pu9Var.l.isEmpty()) {
                                g76Var.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 0), false);
                            }
                            g76Var.q(ea4Var);
                            g76Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        pu9 pu9Var2 = xu9Var2.d;
                        if (!pu9Var2.i.isEmpty()) {
                            final g76 g76Var2 = new g76(yu9Var.c, yu9Var.K0, yu9Var.W1, false, true, false);
                            g76Var2.t = false;
                            g76Var2.q0 = true;
                            g76Var2.d0(0.0f, cn.M(-8.0f));
                            g76Var2.i0 = true;
                            g76Var2.p = new yq1(g76Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pu9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i3 = yu9Var.a;
                            Context context3 = context;
                            ea4 ea4Var2 = new ea4(context3, i3, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var3 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var3.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var2;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var3 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var3.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = pu9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList3.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var3.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 2);
                            ea4Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView2, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var2 = new t04(context3, yu9Var.K0);
                            t04Var2.setTextSize(1, 16.0f);
                            t04Var2.setInputType(573441);
                            t04Var2.setRawInputType(573441);
                            n9c.D(t04Var2, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var2, 30, l8c.A6, yu9Var.K0);
                            t04Var2.setCursorSize(cn.M(19.0f));
                            t04Var2.setCursorWidth(1.5f);
                            t04Var2.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var2, l8c.y8, yu9Var.K0);
                            t04Var2.setBackground(null);
                            frameLayout2.addView(t04Var2, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var2.addTextChangedListener(new h10(strArr2, ea4Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g76Var2.r(frameLayout2, mgf.o(-1, 44));
                                g76Var2.k();
                            }
                            if (!pu9Var2.m.isEmpty()) {
                                g76Var2.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 1), false);
                            }
                            g76Var2.q(ea4Var2);
                            g76Var2.c0();
                            break;
                        }
                        break;
                    default:
                        pu9 pu9Var3 = xu9Var2.d;
                        if (!pu9Var3.j.isEmpty()) {
                            final g76 g76Var3 = new g76(yu9Var.c, yu9Var.K0, yu9Var.X1, false, true, false);
                            g76Var3.t = false;
                            g76Var3.q0 = true;
                            g76Var3.d0(0.0f, cn.M(-8.0f));
                            g76Var3.i0 = true;
                            g76Var3.p = new yq1(g76Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pu9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            Context context4 = context;
                            ea4 ea4Var3 = new ea4(context4, yu9Var.a, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var32 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var3;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var32 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pu9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var32.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 3);
                            ea4Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView3, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var3 = new t04(context4, yu9Var.K0);
                            t04Var3.setTextSize(1, 16.0f);
                            t04Var3.setInputType(573441);
                            t04Var3.setRawInputType(573441);
                            n9c.D(t04Var3, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var3, 30, l8c.A6, yu9Var.K0);
                            t04Var3.setCursorSize(cn.M(19.0f));
                            t04Var3.setCursorWidth(1.5f);
                            t04Var3.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var3, l8c.y8, yu9Var.K0);
                            t04Var3.setBackground(null);
                            frameLayout3.addView(t04Var3, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var3.addTextChangedListener(new h10(strArr3, ea4Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g76Var3.r(frameLayout3, mgf.o(-1, 44));
                                g76Var3.k();
                            }
                            if (!pu9Var3.n.isEmpty()) {
                                g76Var3.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 2), false);
                            }
                            g76Var3.q(ea4Var3);
                            g76Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        gu9 gu9Var3 = new gu9(context, this.K0);
        this.W1 = gu9Var3;
        gu9Var3.setValue(xo6.M0(2131750269, null));
        linearLayout.addView(gu9Var3, mgf.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        gu9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: wu9
            public final /* synthetic */ yu9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final xu9 xu9Var2 = xu9Var;
                yu9 yu9Var = this.b;
                switch (b32) {
                    case 0:
                        pu9 pu9Var = xu9Var2.d;
                        if (!pu9Var.h.isEmpty()) {
                            final g76 g76Var = new g76(yu9Var.c, yu9Var.K0, yu9Var.V1, false, true, false);
                            g76Var.t = false;
                            g76Var.q0 = true;
                            g76Var.d0(0.0f, cn.M(-8.0f));
                            g76Var.i0 = true;
                            g76Var.p = new yq1(g76Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pu9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i = yu9Var.a;
                            Context context2 = context;
                            ea4 ea4Var = new ea4(context2, i, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var32 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var32 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pu9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var32.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 1);
                            ea4Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var = new t04(context2, yu9Var.K0);
                            t04Var.setTextSize(1, 16.0f);
                            t04Var.setInputType(573441);
                            t04Var.setRawInputType(573441);
                            n9c.D(t04Var, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var, 30, l8c.A6, yu9Var.K0);
                            t04Var.setCursorSize(cn.M(19.0f));
                            t04Var.setCursorWidth(1.5f);
                            t04Var.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var, l8c.y8, yu9Var.K0);
                            t04Var.setBackground(null);
                            frameLayout.addView(t04Var, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var.addTextChangedListener(new h10(strArr, ea4Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g76Var.r(frameLayout, mgf.o(-1, 44));
                                g76Var.k();
                            }
                            if (!pu9Var.l.isEmpty()) {
                                g76Var.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 0), false);
                            }
                            g76Var.q(ea4Var);
                            g76Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        pu9 pu9Var2 = xu9Var2.d;
                        if (!pu9Var2.i.isEmpty()) {
                            final g76 g76Var2 = new g76(yu9Var.c, yu9Var.K0, yu9Var.W1, false, true, false);
                            g76Var2.t = false;
                            g76Var2.q0 = true;
                            g76Var2.d0(0.0f, cn.M(-8.0f));
                            g76Var2.i0 = true;
                            g76Var2.p = new yq1(g76Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pu9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i3 = yu9Var.a;
                            Context context3 = context;
                            ea4 ea4Var2 = new ea4(context3, i3, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var32 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var2;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var32 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pu9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var32.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 2);
                            ea4Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView2, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var2 = new t04(context3, yu9Var.K0);
                            t04Var2.setTextSize(1, 16.0f);
                            t04Var2.setInputType(573441);
                            t04Var2.setRawInputType(573441);
                            n9c.D(t04Var2, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var2, 30, l8c.A6, yu9Var.K0);
                            t04Var2.setCursorSize(cn.M(19.0f));
                            t04Var2.setCursorWidth(1.5f);
                            t04Var2.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var2, l8c.y8, yu9Var.K0);
                            t04Var2.setBackground(null);
                            frameLayout2.addView(t04Var2, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var2.addTextChangedListener(new h10(strArr2, ea4Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g76Var2.r(frameLayout2, mgf.o(-1, 44));
                                g76Var2.k();
                            }
                            if (!pu9Var2.m.isEmpty()) {
                                g76Var2.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 1), false);
                            }
                            g76Var2.q(ea4Var2);
                            g76Var2.c0();
                            break;
                        }
                        break;
                    default:
                        pu9 pu9Var3 = xu9Var2.d;
                        if (!pu9Var3.j.isEmpty()) {
                            final g76 g76Var3 = new g76(yu9Var.c, yu9Var.K0, yu9Var.X1, false, true, false);
                            g76Var3.t = false;
                            g76Var3.q0 = true;
                            g76Var3.d0(0.0f, cn.M(-8.0f));
                            g76Var3.i0 = true;
                            g76Var3.p = new yq1(g76Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pu9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            Context context4 = context;
                            ea4 ea4Var3 = new ea4(context4, yu9Var.a, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var32 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var3;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var32 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pu9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var32.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 3);
                            ea4Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView3, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var3 = new t04(context4, yu9Var.K0);
                            t04Var3.setTextSize(1, 16.0f);
                            t04Var3.setInputType(573441);
                            t04Var3.setRawInputType(573441);
                            n9c.D(t04Var3, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var3, 30, l8c.A6, yu9Var.K0);
                            t04Var3.setCursorSize(cn.M(19.0f));
                            t04Var3.setCursorWidth(1.5f);
                            t04Var3.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var3, l8c.y8, yu9Var.K0);
                            t04Var3.setBackground(null);
                            frameLayout3.addView(t04Var3, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var3.addTextChangedListener(new h10(strArr3, ea4Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g76Var3.r(frameLayout3, mgf.o(-1, 44));
                                g76Var3.k();
                            }
                            if (!pu9Var3.n.isEmpty()) {
                                g76Var3.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 2), false);
                            }
                            g76Var3.q(ea4Var3);
                            g76Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        gu9 gu9Var4 = new gu9(context, this.K0);
        this.X1 = gu9Var4;
        gu9Var4.setValue(xo6.M0(2131750261, null));
        linearLayout.addView(gu9Var4, mgf.t(-2, -2, 16, 0, 0, 0, 0));
        gu9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: wu9
            public final /* synthetic */ yu9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final xu9 xu9Var2 = xu9Var;
                yu9 yu9Var = this.b;
                switch (b32) {
                    case 0:
                        pu9 pu9Var = xu9Var2.d;
                        if (!pu9Var.h.isEmpty()) {
                            final g76 g76Var = new g76(yu9Var.c, yu9Var.K0, yu9Var.V1, false, true, false);
                            g76Var.t = false;
                            g76Var.q0 = true;
                            g76Var.d0(0.0f, cn.M(-8.0f));
                            g76Var.i0 = true;
                            g76Var.p = new yq1(g76Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pu9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i = yu9Var.a;
                            Context context2 = context;
                            ea4 ea4Var = new ea4(context2, i, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var32 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var32 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pu9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var32.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 1);
                            ea4Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var = new t04(context2, yu9Var.K0);
                            t04Var.setTextSize(1, 16.0f);
                            t04Var.setInputType(573441);
                            t04Var.setRawInputType(573441);
                            n9c.D(t04Var, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var, 30, l8c.A6, yu9Var.K0);
                            t04Var.setCursorSize(cn.M(19.0f));
                            t04Var.setCursorWidth(1.5f);
                            t04Var.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var, l8c.y8, yu9Var.K0);
                            t04Var.setBackground(null);
                            frameLayout.addView(t04Var, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var.addTextChangedListener(new h10(strArr, ea4Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g76Var.r(frameLayout, mgf.o(-1, 44));
                                g76Var.k();
                            }
                            if (!pu9Var.l.isEmpty()) {
                                g76Var.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 0), false);
                            }
                            g76Var.q(ea4Var);
                            g76Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        pu9 pu9Var2 = xu9Var2.d;
                        if (!pu9Var2.i.isEmpty()) {
                            final g76 g76Var2 = new g76(yu9Var.c, yu9Var.K0, yu9Var.W1, false, true, false);
                            g76Var2.t = false;
                            g76Var2.q0 = true;
                            g76Var2.d0(0.0f, cn.M(-8.0f));
                            g76Var2.i0 = true;
                            g76Var2.p = new yq1(g76Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pu9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            int i3 = yu9Var.a;
                            Context context3 = context;
                            ea4 ea4Var2 = new ea4(context3, i3, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var32 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var2;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var32 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pu9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var32.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 2);
                            ea4Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView2, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var2 = new t04(context3, yu9Var.K0);
                            t04Var2.setTextSize(1, 16.0f);
                            t04Var2.setInputType(573441);
                            t04Var2.setRawInputType(573441);
                            n9c.D(t04Var2, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var2, 30, l8c.A6, yu9Var.K0);
                            t04Var2.setCursorSize(cn.M(19.0f));
                            t04Var2.setCursorWidth(1.5f);
                            t04Var2.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var2, l8c.y8, yu9Var.K0);
                            t04Var2.setBackground(null);
                            frameLayout2.addView(t04Var2, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var2.addTextChangedListener(new h10(strArr2, ea4Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g76Var2.r(frameLayout2, mgf.o(-1, 44));
                                g76Var2.k();
                            }
                            if (!pu9Var2.m.isEmpty()) {
                                g76Var2.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 1), false);
                            }
                            g76Var2.q(ea4Var2);
                            g76Var2.c0();
                            break;
                        }
                        break;
                    default:
                        pu9 pu9Var3 = xu9Var2.d;
                        if (!pu9Var3.j.isEmpty()) {
                            final g76 g76Var3 = new g76(yu9Var.c, yu9Var.K0, yu9Var.X1, false, true, false);
                            g76Var3.t = false;
                            g76Var3.q0 = true;
                            g76Var3.d0(0.0f, cn.M(-8.0f));
                            g76Var3.i0 = true;
                            g76Var3.p = new yq1(g76Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pu9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: qu9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    xu9 xu9Var3 = xu9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xu9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xu9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xu9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 != null) {
                                                return num6.intValue() - num5.intValue();
                                            }
                                            return -1;
                                    }
                                }
                            });
                            Context context4 = context;
                            ea4 ea4Var3 = new ea4(context4, yu9Var.a, 0, false, new dyc() { // from class: ru9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r3v17, types: [int] */
                                /* JADX WARN: Type inference failed for: r3v19 */
                                /* JADX WARN: Type inference failed for: r3v20 */
                                @Override // dyc
                                public final void a(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xu9 xu9Var3 = xu9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            pu9 pu9Var22 = xu9Var3.d;
                                            boolean isEmpty = pu9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pu9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || dg9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) pu9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = ju9.b;
                                                    htc M = htc.M(ju9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z2 = (isEmpty || contains) ? false : true;
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = xo6.M0(2131749877, null);
                                                int i5 = eu9.b;
                                                htc M2 = htc.M(eu9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            pu9 pu9Var32 = xu9Var3.d;
                                            boolean isEmpty2 = pu9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pu9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || dg9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) pu9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = bu9.b;
                                                    htc M4 = htc.M(bu9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z3 = (isEmpty2 || contains2) ? false : true;
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = xo6.M0(2131749883, null);
                                                int i8 = eu9.b;
                                                htc M5 = htc.M(eu9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            pu9 pu9Var4 = xu9Var3.d;
                                            boolean isEmpty3 = pu9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = pu9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || dg9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) pu9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    ?? intValue3 = num3 == null ? z4 : num3.intValue();
                                                    int i10 = mu9.b;
                                                    htc M6 = htc.M(mu9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = intValue3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        z5 = (isEmpty3 || contains3) ? z4 : true;
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = xo6.M0(2131749875, null);
                                                int i11 = eu9.b;
                                                htc M7 = htc.M(eu9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new iyc() { // from class: su9
                                @Override // iyc
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    int i32 = 0;
                                    g76 g76Var22 = g76Var3;
                                    xu9 xu9Var3 = xu9Var2;
                                    htc htcVar = (htc) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) htcVar.H).document.id;
                                            boolean contains = xu9Var3.d.l.contains(Long.valueOf(j));
                                            pu9 pu9Var22 = xu9Var3.d;
                                            if (contains) {
                                                pu9Var22.l.remove(Long.valueOf(j));
                                            } else {
                                                HashSet hashSet = pu9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pu9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            }
                                            pu9Var22.r();
                                            g76Var22.v();
                                            break;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) htcVar.H).backdrop_id;
                                            boolean contains2 = xu9Var3.d.m.contains(Integer.valueOf(i4));
                                            pu9 pu9Var32 = xu9Var3.d;
                                            if (contains2) {
                                                pu9Var32.m.remove(Integer.valueOf(i4));
                                            } else {
                                                HashSet hashSet2 = pu9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pu9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            }
                                            pu9Var32.r();
                                            g76Var22.v();
                                            break;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) htcVar.H).document.id;
                                            boolean contains3 = xu9Var3.d.n.contains(Long.valueOf(j3));
                                            pu9 pu9Var4 = xu9Var3.d;
                                            if (contains3) {
                                                pu9Var4.n.remove(Long.valueOf(j3));
                                            } else {
                                                HashSet hashSet3 = pu9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pu9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            }
                                            pu9Var4.r();
                                            g76Var22.v();
                                            break;
                                    }
                                }
                            }, null, yu9Var.K0, (byte) 3);
                            ea4Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            n9c.s(imageView3, l8c.z8, yu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, mgf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            t04 t04Var3 = new t04(context4, yu9Var.K0);
                            t04Var3.setTextSize(1, 16.0f);
                            t04Var3.setInputType(573441);
                            t04Var3.setRawInputType(573441);
                            n9c.D(t04Var3, l8c.u6, yu9Var.K0);
                            n9c.l(t04Var3, 30, l8c.A6, yu9Var.K0);
                            t04Var3.setCursorSize(cn.M(19.0f));
                            t04Var3.setCursorWidth(1.5f);
                            t04Var3.setHint(xo6.M0(2131749876, null));
                            n9c.X(t04Var3, l8c.y8, yu9Var.K0);
                            t04Var3.setBackground(null);
                            frameLayout3.addView(t04Var3, mgf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            t04Var3.addTextChangedListener(new h10(strArr3, ea4Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g76Var3.r(frameLayout3, mgf.o(-1, 44));
                                g76Var3.k();
                            }
                            if (!pu9Var3.n.isEmpty()) {
                                g76Var3.b(R.drawable.msg_select, xo6.M0(2131745223, null), new tu9(xu9Var2, (byte) 2), false);
                            }
                            g76Var3.q(ea4Var3);
                            g76Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        ai5 ai5Var = new ai5(3);
        ai5Var.O = new wt0(this, (byte) 15);
        this.m1.setLayoutManager(ai5Var);
        this.m1.setOnItemClickListener(new ol8((Object) this, (Object) xu9Var, (byte) 24));
        this.m1.setPadding(cn.M(8.0f) + this.v0, 0, cn.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new lk7(this, (byte) 16));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.m1.setItemAnimator(th3Var);
        this.m1.setItemSelectorColorProvider(new qf8((byte) 29));
        vcb vcbVar = new vcb(context);
        this.Y1 = vcbVar;
        int M = cn.M(20.0f);
        int M2 = cn.M(9.0f);
        vcbVar.h = M;
        vcbVar.n = M2;
        vcbVar.setRoundRadius(cn.M(22.0f));
        vcbVar.setFullRect(true);
        cn.o2(new fz9(vcbVar, (byte) 12), 12.0f, 12, new ArrayList());
        vcbVar.setPivotY(0.0f);
        this.c.addView(vcbVar, mgf.e(-1, -2, 55));
        this.g2.O(false);
        xu9Var.h = new uu9(this, (byte) 1);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        zb zbVar = new zb(this, uo9Var, getContext(), this.a, new mz8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override // k11
    public final CharSequence F0() {
        String str = this.R1;
        return str != null ? str : xo6.M0(2131749635, null);
    }

    @Override // k11
    public final void K0(float f) {
        float y = this.b.getY() + f;
        vcb vcbVar = this.Y1;
        float measuredHeight = y - vcbVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + cn.M(8.0f)) / vcbVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / cn.O(128.0f))));
        }
        vcbVar.setScaleX(l);
        vcbVar.setScaleY(l);
        vcbVar.setAlpha(cn.B1(l, 0.5f, 1.0f));
        vcbVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        htc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            uo9 uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                break;
            }
            View childAt = uo9Var.getChildAt(i);
            if ((childAt instanceof pt4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        xu9 xu9Var = this.S1;
        if (z) {
            xu9Var.c.a();
        }
        if (z2) {
            xu9Var.d.q(false);
        }
    }
}
