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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yd9 extends nz0 {
    public static final /* synthetic */ int i2 = 0;
    public final String R1;
    public final xd9 S1;
    public final HorizontalScrollView T1;
    public final hd9 U1;
    public final hd9 V1;
    public final hd9 W1;
    public final hd9 X1;
    public final ora Y1;
    public boolean Z1;
    public cqa a2;
    public opa b2;
    public h62 c2;
    public uo1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd9(final Context context, String str, final xd9 xd9Var) {
        super(2, (ave) null, context, false);
        final byte b = 2;
        final byte b2 = 0;
        this.e2 = new HashSet();
        this.D1 = pm.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = xd9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(11.0f), pm.M(6.0f), pm.M(11.0f), pm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        hd9 hd9Var = new hd9(context, this.K0);
        this.U1 = hd9Var;
        hd9Var.setSorting(xd9Var.d.s);
        linearLayout.addView(hd9Var, f2i.t(-2, -2, 16, 0, 0, 6, 0));
        hd9Var.setOnClickListener(new pr8(this, xd9Var, (byte) 6));
        hd9 hd9Var2 = new hd9(context, this.K0);
        this.V1 = hd9Var2;
        hd9Var2.setValue(md6.M0(2131750267, null));
        linearLayout.addView(hd9Var2, f2i.t(-2, -2, 16, 0, 0, 6, 0));
        hd9Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wd9
            public final /* synthetic */ yd9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                final xd9 xd9Var2 = xd9Var;
                yd9 yd9Var = this.b;
                switch (b3) {
                    case 0:
                        pd9 pd9Var = xd9Var2.d;
                        if (!pd9Var.h.isEmpty()) {
                            final uv5 uv5Var = new uv5(yd9Var.c, yd9Var.K0, yd9Var.V1, false, true, false);
                            uv5Var.t = false;
                            uv5Var.q0 = true;
                            uv5Var.d0(0.0f, pm.M(-8.0f));
                            uv5Var.i0 = true;
                            uv5Var.p = new io1(uv5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pd9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b5 = b4;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b5) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            int i = yd9Var.a;
                            Context context2 = context;
                            t24 t24Var = new t24(context2, i, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b5 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList2 = arrayList;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b5) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var2 = xd9Var3.d;
                                            boolean isEmpty = pd9Var2.m.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var2.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var2.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var3 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var3.n.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var3.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var3.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num3 != null ? z : num3.intValue();
                                                            int i10 = ld9.b;
                                                            zef M5 = zef.M(ld9.class);
                                                            M5.H = wwcVar;
                                                            M5.m = lowerCase3;
                                                            M5.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M5.N(z2);
                                                            arrayList5.add(M5);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num32 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num32 != null) {
                                                }
                                                int i102 = ld9.b;
                                                zef M52 = zef.M(ld9.class);
                                                M52.H = wwcVar;
                                                M52.m = lowerCase3;
                                                M52.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52.N(z2);
                                                arrayList5.add(M52);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b5 = b4;
                                    uv5 uv5Var2 = uv5Var;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b5) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var2 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var2.h.size());
                                            pd9Var2.s();
                                            uv5Var2.v();
                                            break;
                                        case 1:
                                            int i3 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i3);
                                            pd9 pd9Var3 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var3.i.size());
                                            pd9Var3.s();
                                            uv5Var2.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var2.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 2);
                            t24Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var = new ou3(context2, yd9Var.K0);
                            ou3Var.setTextSize(1, 16.0f);
                            ou3Var.setInputType(573441);
                            ou3Var.setRawInputType(573441);
                            fwe.D(ou3Var, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var, 30, eve.A6, yd9Var.K0);
                            ou3Var.setCursorSize(pm.M(19.0f));
                            ou3Var.setCursorWidth(1.5f);
                            ou3Var.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var, eve.y8, yd9Var.K0);
                            ou3Var.setBackground(null);
                            frameLayout.addView(ou3Var, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var.addTextChangedListener(new l00(strArr, t24Var, false, (byte) 12));
                            if (arrayList.size() > 8) {
                                uv5Var.r(frameLayout, f2i.o(-1, 44));
                                uv5Var.k();
                            }
                            if (!pd9Var.m.isEmpty()) {
                                uv5Var.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 0), false);
                            }
                            uv5Var.q(t24Var);
                            uv5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        pd9 pd9Var2 = xd9Var2.d;
                        if (!pd9Var2.i.isEmpty()) {
                            final uv5 uv5Var2 = new uv5(yd9Var.c, yd9Var.K0, yd9Var.W1, false, true, false);
                            uv5Var2.t = false;
                            uv5Var2.q0 = true;
                            uv5Var2.d0(0.0f, pm.M(-8.0f));
                            uv5Var2.i0 = true;
                            uv5Var2.p = new io1(uv5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pd9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            int i3 = yd9Var.a;
                            Context context3 = context;
                            t24 t24Var2 = new t24(context3, i3, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var3 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var3.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var3.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var3.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num32 != null ? z : num32.intValue();
                                                            int i102 = ld9.b;
                                                            zef M52 = zef.M(ld9.class);
                                                            M52.H = wwcVar;
                                                            M52.m = lowerCase3;
                                                            M52.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M52.N(z2);
                                                            arrayList5.add(M52);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num322 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num322 != null) {
                                                }
                                                int i1022 = ld9.b;
                                                zef M522 = zef.M(ld9.class);
                                                M522.H = wwcVar;
                                                M522.m = lowerCase3;
                                                M522.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522.N(z2);
                                                arrayList5.add(M522);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    uv5 uv5Var22 = uv5Var2;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var3 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var3.i.size());
                                            pd9Var3.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 3);
                            t24Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView2, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var2 = new ou3(context3, yd9Var.K0);
                            ou3Var2.setTextSize(1, 16.0f);
                            ou3Var2.setInputType(573441);
                            ou3Var2.setRawInputType(573441);
                            fwe.D(ou3Var2, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var2, 30, eve.A6, yd9Var.K0);
                            ou3Var2.setCursorSize(pm.M(19.0f));
                            ou3Var2.setCursorWidth(1.5f);
                            ou3Var2.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var2, eve.y8, yd9Var.K0);
                            ou3Var2.setBackground(null);
                            frameLayout2.addView(ou3Var2, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var2.addTextChangedListener(new l00(strArr2, t24Var2, false, (byte) 13));
                            if (arrayList2.size() > 8) {
                                uv5Var2.r(frameLayout2, f2i.o(-1, 44));
                                uv5Var2.k();
                            }
                            if (!pd9Var2.n.isEmpty()) {
                                uv5Var2.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 1), false);
                            }
                            uv5Var2.q(t24Var2);
                            uv5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        pd9 pd9Var3 = xd9Var2.d;
                        if (!pd9Var3.j.isEmpty()) {
                            final uv5 uv5Var3 = new uv5(yd9Var.c, yd9Var.K0, yd9Var.X1, false, true, false);
                            uv5Var3.t = false;
                            uv5Var3.q0 = true;
                            uv5Var3.d0(0.0f, pm.M(-8.0f));
                            uv5Var3.i0 = true;
                            uv5Var3.p = new io1(uv5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pd9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            t24 t24Var3 = new t24(context4, yd9Var.a, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var32.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var32.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num322 != null ? z : num322.intValue();
                                                            int i1022 = ld9.b;
                                                            zef M522 = zef.M(ld9.class);
                                                            M522.H = wwcVar;
                                                            M522.m = lowerCase3;
                                                            M522.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M522.N(z2);
                                                            arrayList5.add(M522);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num3222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num3222 != null) {
                                                }
                                                int i10222 = ld9.b;
                                                zef M5222 = zef.M(ld9.class);
                                                M5222.H = wwcVar;
                                                M5222.m = lowerCase3;
                                                M5222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222.N(z2);
                                                arrayList5.add(M5222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    uv5 uv5Var22 = uv5Var3;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var32.i.size());
                                            pd9Var32.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 4);
                            t24Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView3, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var3 = new ou3(context4, yd9Var.K0);
                            ou3Var3.setTextSize(1, 16.0f);
                            ou3Var3.setInputType(573441);
                            ou3Var3.setRawInputType(573441);
                            fwe.D(ou3Var3, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var3, 30, eve.A6, yd9Var.K0);
                            ou3Var3.setCursorSize(pm.M(19.0f));
                            ou3Var3.setCursorWidth(1.5f);
                            ou3Var3.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var3, eve.y8, yd9Var.K0);
                            ou3Var3.setBackground(null);
                            frameLayout3.addView(ou3Var3, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var3.addTextChangedListener(new l00(strArr3, t24Var3, false, (byte) 14));
                            if (arrayList3.size() > 8) {
                                uv5Var3.r(frameLayout3, f2i.o(-1, 44));
                                uv5Var3.k();
                            }
                            if (!pd9Var3.o.isEmpty()) {
                                uv5Var3.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 2), false);
                            }
                            uv5Var3.q(t24Var3);
                            uv5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        hd9 hd9Var3 = new hd9(context, this.K0);
        this.W1 = hd9Var3;
        hd9Var3.setValue(md6.M0(2131750268, null));
        linearLayout.addView(hd9Var3, f2i.t(-2, -2, 16, 0, 0, 6, 0));
        final byte b3 = 1;
        hd9Var3.setOnClickListener(new View.OnClickListener(this) { // from class: wd9
            public final /* synthetic */ yd9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                final xd9 xd9Var2 = xd9Var;
                yd9 yd9Var = this.b;
                switch (b32) {
                    case 0:
                        pd9 pd9Var = xd9Var2.d;
                        if (!pd9Var.h.isEmpty()) {
                            final uv5 uv5Var = new uv5(yd9Var.c, yd9Var.K0, yd9Var.V1, false, true, false);
                            uv5Var.t = false;
                            uv5Var.q0 = true;
                            uv5Var.d0(0.0f, pm.M(-8.0f));
                            uv5Var.i0 = true;
                            uv5Var.p = new io1(uv5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pd9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            int i = yd9Var.a;
                            Context context2 = context;
                            t24 t24Var = new t24(context2, i, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var32.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var32.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num3222 != null ? z : num3222.intValue();
                                                            int i10222 = ld9.b;
                                                            zef M5222 = zef.M(ld9.class);
                                                            M5222.H = wwcVar;
                                                            M5222.m = lowerCase3;
                                                            M5222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M5222.N(z2);
                                                            arrayList5.add(M5222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num32222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num32222 != null) {
                                                }
                                                int i102222 = ld9.b;
                                                zef M52222 = zef.M(ld9.class);
                                                M52222.H = wwcVar;
                                                M52222.m = lowerCase3;
                                                M52222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52222.N(z2);
                                                arrayList5.add(M52222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    uv5 uv5Var22 = uv5Var;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var32.i.size());
                                            pd9Var32.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 2);
                            t24Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var = new ou3(context2, yd9Var.K0);
                            ou3Var.setTextSize(1, 16.0f);
                            ou3Var.setInputType(573441);
                            ou3Var.setRawInputType(573441);
                            fwe.D(ou3Var, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var, 30, eve.A6, yd9Var.K0);
                            ou3Var.setCursorSize(pm.M(19.0f));
                            ou3Var.setCursorWidth(1.5f);
                            ou3Var.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var, eve.y8, yd9Var.K0);
                            ou3Var.setBackground(null);
                            frameLayout.addView(ou3Var, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var.addTextChangedListener(new l00(strArr, t24Var, false, (byte) 12));
                            if (arrayList.size() > 8) {
                                uv5Var.r(frameLayout, f2i.o(-1, 44));
                                uv5Var.k();
                            }
                            if (!pd9Var.m.isEmpty()) {
                                uv5Var.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 0), false);
                            }
                            uv5Var.q(t24Var);
                            uv5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        pd9 pd9Var2 = xd9Var2.d;
                        if (!pd9Var2.i.isEmpty()) {
                            final uv5 uv5Var2 = new uv5(yd9Var.c, yd9Var.K0, yd9Var.W1, false, true, false);
                            uv5Var2.t = false;
                            uv5Var2.q0 = true;
                            uv5Var2.d0(0.0f, pm.M(-8.0f));
                            uv5Var2.i0 = true;
                            uv5Var2.p = new io1(uv5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pd9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            int i3 = yd9Var.a;
                            Context context3 = context;
                            t24 t24Var2 = new t24(context3, i3, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var32.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var32.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num32222 != null ? z : num32222.intValue();
                                                            int i102222 = ld9.b;
                                                            zef M52222 = zef.M(ld9.class);
                                                            M52222.H = wwcVar;
                                                            M52222.m = lowerCase3;
                                                            M52222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M52222.N(z2);
                                                            arrayList5.add(M52222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num322222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num322222 != null) {
                                                }
                                                int i1022222 = ld9.b;
                                                zef M522222 = zef.M(ld9.class);
                                                M522222.H = wwcVar;
                                                M522222.m = lowerCase3;
                                                M522222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522222.N(z2);
                                                arrayList5.add(M522222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    uv5 uv5Var22 = uv5Var2;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var32.i.size());
                                            pd9Var32.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 3);
                            t24Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView2, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var2 = new ou3(context3, yd9Var.K0);
                            ou3Var2.setTextSize(1, 16.0f);
                            ou3Var2.setInputType(573441);
                            ou3Var2.setRawInputType(573441);
                            fwe.D(ou3Var2, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var2, 30, eve.A6, yd9Var.K0);
                            ou3Var2.setCursorSize(pm.M(19.0f));
                            ou3Var2.setCursorWidth(1.5f);
                            ou3Var2.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var2, eve.y8, yd9Var.K0);
                            ou3Var2.setBackground(null);
                            frameLayout2.addView(ou3Var2, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var2.addTextChangedListener(new l00(strArr2, t24Var2, false, (byte) 13));
                            if (arrayList2.size() > 8) {
                                uv5Var2.r(frameLayout2, f2i.o(-1, 44));
                                uv5Var2.k();
                            }
                            if (!pd9Var2.n.isEmpty()) {
                                uv5Var2.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 1), false);
                            }
                            uv5Var2.q(t24Var2);
                            uv5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        pd9 pd9Var3 = xd9Var2.d;
                        if (!pd9Var3.j.isEmpty()) {
                            final uv5 uv5Var3 = new uv5(yd9Var.c, yd9Var.K0, yd9Var.X1, false, true, false);
                            uv5Var3.t = false;
                            uv5Var3.q0 = true;
                            uv5Var3.d0(0.0f, pm.M(-8.0f));
                            uv5Var3.i0 = true;
                            uv5Var3.p = new io1(uv5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pd9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            t24 t24Var3 = new t24(context4, yd9Var.a, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var32.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var32.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num322222 != null ? z : num322222.intValue();
                                                            int i1022222 = ld9.b;
                                                            zef M522222 = zef.M(ld9.class);
                                                            M522222.H = wwcVar;
                                                            M522222.m = lowerCase3;
                                                            M522222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M522222.N(z2);
                                                            arrayList5.add(M522222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num3222222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num3222222 != null) {
                                                }
                                                int i10222222 = ld9.b;
                                                zef M5222222 = zef.M(ld9.class);
                                                M5222222.H = wwcVar;
                                                M5222222.m = lowerCase3;
                                                M5222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222222.N(z2);
                                                arrayList5.add(M5222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    uv5 uv5Var22 = uv5Var3;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var32.i.size());
                                            pd9Var32.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 4);
                            t24Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView3, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var3 = new ou3(context4, yd9Var.K0);
                            ou3Var3.setTextSize(1, 16.0f);
                            ou3Var3.setInputType(573441);
                            ou3Var3.setRawInputType(573441);
                            fwe.D(ou3Var3, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var3, 30, eve.A6, yd9Var.K0);
                            ou3Var3.setCursorSize(pm.M(19.0f));
                            ou3Var3.setCursorWidth(1.5f);
                            ou3Var3.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var3, eve.y8, yd9Var.K0);
                            ou3Var3.setBackground(null);
                            frameLayout3.addView(ou3Var3, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var3.addTextChangedListener(new l00(strArr3, t24Var3, false, (byte) 14));
                            if (arrayList3.size() > 8) {
                                uv5Var3.r(frameLayout3, f2i.o(-1, 44));
                                uv5Var3.k();
                            }
                            if (!pd9Var3.o.isEmpty()) {
                                uv5Var3.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 2), false);
                            }
                            uv5Var3.q(t24Var3);
                            uv5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        hd9 hd9Var4 = new hd9(context, this.K0);
        this.X1 = hd9Var4;
        hd9Var4.setValue(md6.M0(2131750260, null));
        linearLayout.addView(hd9Var4, f2i.t(-2, -2, 16, 0, 0, 0, 0));
        hd9Var4.setOnClickListener(new View.OnClickListener(this) { // from class: wd9
            public final /* synthetic */ yd9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b;
                final xd9 xd9Var2 = xd9Var;
                yd9 yd9Var = this.b;
                switch (b32) {
                    case 0:
                        pd9 pd9Var = xd9Var2.d;
                        if (!pd9Var.h.isEmpty()) {
                            final uv5 uv5Var = new uv5(yd9Var.c, yd9Var.K0, yd9Var.V1, false, true, false);
                            uv5Var.t = false;
                            uv5Var.q0 = true;
                            uv5Var.d0(0.0f, pm.M(-8.0f));
                            uv5Var.i0 = true;
                            uv5Var.p = new io1(uv5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pd9Var.h);
                            final byte b4 = 0;
                            Collections.sort(arrayList, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b4;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            int i = yd9Var.a;
                            Context context2 = context;
                            t24 t24Var = new t24(context2, i, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b4;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var32.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var32.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num3222222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num3222222 != null ? z : num3222222.intValue();
                                                            int i10222222 = ld9.b;
                                                            zef M5222222 = zef.M(ld9.class);
                                                            M5222222.H = wwcVar;
                                                            M5222222.m = lowerCase3;
                                                            M5222222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M5222222.N(z2);
                                                            arrayList5.add(M5222222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num32222222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num32222222 != null) {
                                                }
                                                int i102222222 = ld9.b;
                                                zef M52222222 = zef.M(ld9.class);
                                                M52222222.H = wwcVar;
                                                M52222222.m = lowerCase3;
                                                M52222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M52222222.N(z2);
                                                arrayList5.add(M52222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b4;
                                    uv5 uv5Var22 = uv5Var;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var32.i.size());
                                            pd9Var32.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 2);
                            t24Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var = new ou3(context2, yd9Var.K0);
                            ou3Var.setTextSize(1, 16.0f);
                            ou3Var.setInputType(573441);
                            ou3Var.setRawInputType(573441);
                            fwe.D(ou3Var, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var, 30, eve.A6, yd9Var.K0);
                            ou3Var.setCursorSize(pm.M(19.0f));
                            ou3Var.setCursorWidth(1.5f);
                            ou3Var.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var, eve.y8, yd9Var.K0);
                            ou3Var.setBackground(null);
                            frameLayout.addView(ou3Var, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var.addTextChangedListener(new l00(strArr, t24Var, false, (byte) 12));
                            if (arrayList.size() > 8) {
                                uv5Var.r(frameLayout, f2i.o(-1, 44));
                                uv5Var.k();
                            }
                            if (!pd9Var.m.isEmpty()) {
                                uv5Var.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 0), false);
                            }
                            uv5Var.q(t24Var);
                            uv5Var.c0();
                            break;
                        }
                        break;
                    case 1:
                        pd9 pd9Var2 = xd9Var2.d;
                        if (!pd9Var2.i.isEmpty()) {
                            final uv5 uv5Var2 = new uv5(yd9Var.c, yd9Var.K0, yd9Var.W1, false, true, false);
                            uv5Var2.t = false;
                            uv5Var2.q0 = true;
                            uv5Var2.d0(0.0f, pm.M(-8.0f));
                            uv5Var2.i0 = true;
                            uv5Var2.p = new io1(uv5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pd9Var2.i);
                            final byte b5 = 1;
                            Collections.sort(arrayList2, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b5;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            int i3 = yd9Var.a;
                            Context context3 = context;
                            t24 t24Var2 = new t24(context3, i3, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b5;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var32.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var32.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num32222222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num32222222 != null ? z : num32222222.intValue();
                                                            int i102222222 = ld9.b;
                                                            zef M52222222 = zef.M(ld9.class);
                                                            M52222222.H = wwcVar;
                                                            M52222222.m = lowerCase3;
                                                            M52222222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M52222222.N(z2);
                                                            arrayList5.add(M52222222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num322222222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num322222222 != null) {
                                                }
                                                int i1022222222 = ld9.b;
                                                zef M522222222 = zef.M(ld9.class);
                                                M522222222.H = wwcVar;
                                                M522222222.m = lowerCase3;
                                                M522222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M522222222.N(z2);
                                                arrayList5.add(M522222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b5;
                                    uv5 uv5Var22 = uv5Var2;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var32.i.size());
                                            pd9Var32.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 3);
                            t24Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView2, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var2 = new ou3(context3, yd9Var.K0);
                            ou3Var2.setTextSize(1, 16.0f);
                            ou3Var2.setInputType(573441);
                            ou3Var2.setRawInputType(573441);
                            fwe.D(ou3Var2, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var2, 30, eve.A6, yd9Var.K0);
                            ou3Var2.setCursorSize(pm.M(19.0f));
                            ou3Var2.setCursorWidth(1.5f);
                            ou3Var2.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var2, eve.y8, yd9Var.K0);
                            ou3Var2.setBackground(null);
                            frameLayout2.addView(ou3Var2, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var2.addTextChangedListener(new l00(strArr2, t24Var2, false, (byte) 13));
                            if (arrayList2.size() > 8) {
                                uv5Var2.r(frameLayout2, f2i.o(-1, 44));
                                uv5Var2.k();
                            }
                            if (!pd9Var2.n.isEmpty()) {
                                uv5Var2.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 1), false);
                            }
                            uv5Var2.q(t24Var2);
                            uv5Var2.c0();
                            break;
                        }
                        break;
                    default:
                        pd9 pd9Var3 = xd9Var2.d;
                        if (!pd9Var3.j.isEmpty()) {
                            final uv5 uv5Var3 = new uv5(yd9Var.c, yd9Var.K0, yd9Var.X1, false, true, false);
                            uv5Var3.t = false;
                            uv5Var3.q0 = true;
                            uv5Var3.d0(0.0f, pm.M(-8.0f));
                            uv5Var3.i0 = true;
                            uv5Var3.p = new io1(uv5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pd9Var3.j);
                            final byte b6 = 2;
                            Collections.sort(arrayList3, new Comparator() { // from class: qd9
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    byte b52 = b6;
                                    xd9 xd9Var3 = xd9Var2;
                                    switch (b52) {
                                        case 0:
                                            Integer num = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj).document.id));
                                            Integer num2 = (Integer) xd9Var3.d.p.get(Long.valueOf(((swc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 != null) {
                                                return num2.intValue() - num.intValue();
                                            }
                                            return -1;
                                        case 1:
                                            Integer num3 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj).backdrop_id));
                                            Integer num4 = (Integer) xd9Var3.d.q.get(Integer.valueOf(((qwc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 != null) {
                                                return num4.intValue() - num3.intValue();
                                            }
                                            return -1;
                                        default:
                                            Integer num5 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj).document.id));
                                            Integer num6 = (Integer) xd9Var3.d.r.get(Long.valueOf(((wwc) obj2).document.id));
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
                            t24 t24Var3 = new t24(context4, yd9Var.a, 0, false, new qjf() { // from class: rd9
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
                                /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
                                /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
                                /* JADX WARN: Type inference failed for: r5v22 */
                                /* JADX WARN: Type inference failed for: r5v7, types: [int] */
                                /* JADX WARN: Type inference failed for: r5v9 */
                                @Override // qjf
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void a(Object obj, Object obj2) {
                                    boolean z;
                                    boolean z2;
                                    byte b52 = b6;
                                    boolean z3 = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xd9 xd9Var3 = xd9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = pm.N3(lowerCase);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            boolean isEmpty = pd9Var22.m.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                swc swcVar = (swc) obj3;
                                                boolean z4 = isEmpty || pd9Var22.m.contains(Long.valueOf(swcVar.document.id));
                                                if (TextUtils.isEmpty(lowerCase) || swcVar.name.toLowerCase().startsWith(lowerCase) || swcVar.name.toLowerCase().startsWith(N3) || sr2.A(" ", lowerCase, swcVar.name.toLowerCase()) || swcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) pd9Var22.p.get(Long.valueOf(swcVar.document.id));
                                                    int intValue = num == null ? 0 : num.intValue();
                                                    int i4 = jd9.b;
                                                    zef M = zef.M(jd9.class);
                                                    M.H = swcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        z4 = !isEmpty && z4;
                                                    }
                                                    M.N(z4);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = md6.M0(2131749876, null);
                                                int i5 = fd9.b;
                                                zef M2 = zef.M(fd9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = pm.N3(lowerCase2);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            boolean isEmpty2 = pd9Var32.n.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                qwc qwcVar = (qwc) obj4;
                                                boolean z5 = isEmpty2 || pd9Var32.n.contains(Integer.valueOf(qwcVar.backdrop_id));
                                                if (TextUtils.isEmpty(lowerCase2) || qwcVar.name.toLowerCase().startsWith(lowerCase2) || qwcVar.name.toLowerCase().startsWith(N32) || sr2.A(" ", lowerCase2, qwcVar.name.toLowerCase()) || qwcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) pd9Var32.q.get(Integer.valueOf(qwcVar.backdrop_id));
                                                    int intValue2 = num2 == null ? 0 : num2.intValue();
                                                    int i7 = cd9.b;
                                                    zef M3 = zef.M(cd9.class);
                                                    M3.H = qwcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        z5 = !isEmpty2 && z5;
                                                    }
                                                    M3.N(z5);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = md6.M0(2131749882, null);
                                                int i8 = fd9.b;
                                                zef M4 = zef.M(fd9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                break;
                                            }
                                            break;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = pm.N3(lowerCase3);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            boolean isEmpty3 = pd9Var4.o.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                wwc wwcVar = (wwc) obj5;
                                                if (isEmpty3) {
                                                    z = z3;
                                                } else {
                                                    z = z3;
                                                    if (!pd9Var4.o.contains(Long.valueOf(wwcVar.document.id))) {
                                                        z2 = z;
                                                        if (!TextUtils.isEmpty(lowerCase3) || wwcVar.name.toLowerCase().startsWith(lowerCase3) || wwcVar.name.toLowerCase().startsWith(N33) || sr2.A(" ", lowerCase3, wwcVar.name.toLowerCase()) || wwcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                            Integer num322222222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                            ?? intValue3 = num322222222 != null ? z : num322222222.intValue();
                                                            int i1022222222 = ld9.b;
                                                            zef M522222222 = zef.M(ld9.class);
                                                            M522222222.H = wwcVar;
                                                            M522222222.m = lowerCase3;
                                                            M522222222.A = intValue3;
                                                            if (!TextUtils.isEmpty(lowerCase3)) {
                                                                z2 = (isEmpty3 || !z2) ? z : true;
                                                            }
                                                            M522222222.N(z2);
                                                            arrayList5.add(M522222222);
                                                        }
                                                        z3 = z;
                                                    }
                                                }
                                                z2 = true;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                Integer num3222222222 = (Integer) pd9Var4.r.get(Long.valueOf(wwcVar.document.id));
                                                if (num3222222222 != null) {
                                                }
                                                int i10222222222 = ld9.b;
                                                zef M5222222222 = zef.M(ld9.class);
                                                M5222222222.H = wwcVar;
                                                M5222222222.m = lowerCase3;
                                                M5222222222.A = intValue3;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                }
                                                M5222222222.N(z2);
                                                arrayList5.add(M5222222222);
                                                z3 = z;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = md6.M0(2131749874, null);
                                                int i11 = fd9.b;
                                                zef M6 = zef.M(fd9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, new vjf() { // from class: sd9
                                @Override // vjf
                                public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b52 = b6;
                                    uv5 uv5Var22 = uv5Var3;
                                    xd9 xd9Var3 = xd9Var2;
                                    zef zefVar = (zef) obj;
                                    switch (b52) {
                                        case 0:
                                            long j = ((swc) zefVar.H).document.id;
                                            HashSet hashSet = xd9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            pd9 pd9Var22 = xd9Var3.d;
                                            pd9.A(hashSet, valueOf, pd9Var22.h.size());
                                            pd9Var22.s();
                                            uv5Var22.v();
                                            break;
                                        case 1:
                                            int i32 = ((qwc) zefVar.H).backdrop_id;
                                            HashSet hashSet2 = xd9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            pd9 pd9Var32 = xd9Var3.d;
                                            pd9.A(hashSet2, valueOf2, pd9Var32.i.size());
                                            pd9Var32.s();
                                            uv5Var22.v();
                                            break;
                                        default:
                                            long j2 = ((wwc) zefVar.H).document.id;
                                            HashSet hashSet3 = xd9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            pd9 pd9Var4 = xd9Var3.d;
                                            pd9.A(hashSet3, valueOf3, pd9Var4.j.size());
                                            pd9Var4.s();
                                            uv5Var22.v();
                                            break;
                                    }
                                }
                            }, null, yd9Var.K0, (byte) 4);
                            t24Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(R.drawable.smiles_inputsearch);
                            fwe.s(imageView3, eve.z8, yd9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, f2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ou3 ou3Var3 = new ou3(context4, yd9Var.K0);
                            ou3Var3.setTextSize(1, 16.0f);
                            ou3Var3.setInputType(573441);
                            ou3Var3.setRawInputType(573441);
                            fwe.D(ou3Var3, eve.u6, yd9Var.K0);
                            fwe.l(ou3Var3, 30, eve.A6, yd9Var.K0);
                            ou3Var3.setCursorSize(pm.M(19.0f));
                            ou3Var3.setCursorWidth(1.5f);
                            ou3Var3.setHint(md6.M0(2131749875, null));
                            fwe.X(ou3Var3, eve.y8, yd9Var.K0);
                            ou3Var3.setBackground(null);
                            frameLayout3.addView(ou3Var3, f2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ou3Var3.addTextChangedListener(new l00(strArr3, t24Var3, false, (byte) 14));
                            if (arrayList3.size() > 8) {
                                uv5Var3.r(frameLayout3, f2i.o(-1, 44));
                                uv5Var3.k();
                            }
                            if (!pd9Var3.o.isEmpty()) {
                                uv5Var3.b(R.drawable.msg_select, md6.M0(2131745193, null), new td9(xd9Var2, (byte) 2), false);
                            }
                            uv5Var3.q(t24Var3);
                            uv5Var3.c0();
                            break;
                        }
                        break;
                }
            }
        });
        getContext();
        z85 z85Var = new z85(3);
        byte b4 = 18;
        z85Var.O = new rv(this, b4);
        this.m1.setLayoutManager(z85Var);
        this.m1.setOnItemClickListener(new n78((Object) this, (Object) xd9Var, (byte) 25));
        this.m1.setPadding(pm.M(8.0f) + this.v0, 0, pm.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new d67(this, b4));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        this.m1.setItemSelectorColorProvider(new r28((byte) 28));
        ora oraVar = new ora(context);
        this.Y1 = oraVar;
        int M = pm.M(20.0f);
        int M2 = pm.M(9.0f);
        oraVar.h = M;
        oraVar.n = M2;
        oraVar.setRoundRadius(pm.M(22.0f));
        oraVar.setFullRect(true);
        pm.o2(new tg9(oraVar, (byte) 12), 12.0f, 12, new ArrayList());
        oraVar.setPivotY(0.0f);
        this.c.addView(oraVar, f2i.e(-1, -2, 55));
        this.g2.O(false);
        xd9Var.h = new ud9(this, (byte) 1);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        zb zbVar = new zb(this, a89Var, getContext(), this.a, new uk8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        String str = this.R1;
        return str != null ? str : md6.M0(2131749634, null);
    }

    @Override // nz0
    public final void K0(float f) {
        float y = this.b.getY() + f;
        ora oraVar = this.Y1;
        float measuredHeight = y - oraVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + pm.M(8.0f)) / oraVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / pm.O(128.0f))));
        }
        oraVar.setScaleX(l);
        oraVar.setScaleY(l);
        oraVar.setAlpha(pm.B1(l, 0.5f, 1.0f));
        oraVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        zef G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            a89 a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                break;
            }
            View childAt = a89Var.getChildAt(i);
            if ((childAt instanceof fl4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        xd9 xd9Var = this.S1;
        if (z) {
            xd9Var.c.a();
        }
        if (z2) {
            xd9Var.d.r(false);
        }
    }
}
