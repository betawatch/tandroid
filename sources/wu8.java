// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wu8 extends uh2 implements fq7 {
    public final PointF B0;
    public final int C0;
    public final a D0;
    public boolean E0;
    public boolean F0;
    public final a89 G0;
    public final vu8 H0;
    public long I0;
    public nlb J0;
    public final su8 K0;
    public boolean L0;
    public boolean M0;
    public final boolean N0;
    public vo5 O0;
    public final int P0;
    Path Q0;
    public final RectF R0;
    public final float[] S0;
    public vo5 T0;
    public vo5 U0;
    public pkf V0;
    public ad7 W0;
    public final ArrayList X0;
    public final ArrayList Y0;
    public final ArrayList Z0;
    public final ArrayList a1;
    public final ArrayList b1;
    public final ArrayList c1;
    public final ArrayList d1;
    public final ArrayList e1;
    public final ArrayList f1;
    public int g1;
    public final SparseArray h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public sg8 l1;
    public boolean m1;
    public int n1;
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public ou8 t1;
    public vo5 u1;
    public vo5 v1;

    public wu8(Context context, long j, a aVar, cs8 cs8Var, js8 js8Var, su8 su8Var, ou8 ou8Var) {
        super(context);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = yhf.w0;
        this.P0 = i;
        this.Q0 = new Path();
        this.R0 = new RectF();
        this.S0 = new float[8];
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new ArrayList();
        this.h1 = new SparseArray();
        this.i1 = true;
        this.n1 = -1;
        this.o1 = -1;
        this.t1 = ou8Var;
        byte b = 0;
        setPadding(0, 0, 0, ou8Var == null ? 0 : ou8Var.n);
        if (ou8Var != null) {
            ou8Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.N0 = true;
        this.I0 = j;
        this.G0 = cs8Var;
        this.D0 = aVar;
        vu8 vu8Var = new vu8(this, getContext(), js8Var);
        this.H0 = vu8Var;
        setAdapter((th2) vu8Var);
        this.C0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.K0 = su8Var;
        b(new qu8((ja5) this));
        jq7.f(i).b(this, jq7.d0);
        jq7.f(i).b(this, jq7.a2);
        jq7.f(i).b(this, jq7.Z1);
        jq7.f(i).b(this, jq7.e0);
        jq7.f(i).b(this, jq7.k3);
        ad7 W0 = rd7.w1(i).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new yc7(W0, b));
    }

    public final void A(vo5 vo5Var, vo5 vo5Var2) {
        this.T0 = vo5Var;
        this.Y0.add(0, null);
        this.X0.add(0, null);
        this.b1.add(0, vo5Var);
        this.c1.add(0, vo5Var2);
        this.d1.add(0, null);
        this.a1.add(0, null);
        this.Z0.add(0, null);
        this.e1.add(0, -1);
        this.f1.add(0, Float.valueOf(0.0f));
        this.H0.g();
        L();
        this.u1 = vo5Var;
        this.v1 = vo5Var2;
    }

    public final void B(float f, int i) {
        int i2 = this.n1;
        float f2 = 0.0f;
        if (i2 >= 0 || this.o1 >= 0) {
            if (i2 < 0) {
                i2 = this.o1;
            }
            int k = this.H0.k(i);
            if (this.m1) {
                k--;
            }
            float f3 = k == i2 ? 1.0f - f : (getRealCount() <= 0 || (k + (-1)) % getRealCount() != i2) ? (getRealCount() <= 0 || (k + 1) % getRealCount() != i2) ? 0.0f : (1.0f - f) + 1.0f : (1.0f - f) - 1.0f;
            if (f3 > 1.0f) {
                f3 = 2.0f - f3;
            }
            f2 = Utilities.i(f3, 1.0f, 0.0f);
        }
        setCustomAvatarProgress(f2);
    }

    public final vo5 C(vo5 vo5Var, vo5 vo5Var2) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (vo5Var == null) {
            return null;
        }
        int i = 0;
        while (i < 2) {
            ArrayList arrayList = i == 0 ? this.c1 : this.b1;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                vo5 vo5Var3 = (vo5) arrayList.get(i2);
                if (vo5Var3 != null && (tL_fileLocationToBeDeprecated = vo5Var3.f) != null) {
                    int i3 = vo5Var3.a;
                    if (i3 == vo5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = vo5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (vo5) this.a1.get(i2);
                        }
                    }
                    if (i3 == vo5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = vo5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (vo5) this.a1.get(i2);
                        }
                    } else {
                        continue;
                    }
                }
            }
            i++;
        }
        return null;
    }

    public final vo5 D(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i >= arrayList.size()) {
            return null;
        }
        vo5 vo5Var = (vo5) this.a1.get(i);
        return vo5Var != null ? vo5Var : (vo5) arrayList.get(i);
    }

    public final View E(int i) {
        vu8 vu8Var = this.H0;
        if (vu8Var == null) {
            return null;
        }
        ArrayList arrayList = vu8Var.c;
        if (arrayList.size() <= i || i < 0) {
            return null;
        }
        tu8 tu8Var = (tu8) arrayList.get(i);
        uu8 uu8Var = tu8Var.b;
        return uu8Var == null ? tu8Var.c : uu8Var;
    }

    public final TLRPC.Photo F(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.Z0;
        if (i < arrayList.size()) {
            return (TLRPC.Photo) arrayList.get(i);
        }
        return null;
    }

    public final vo5 G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.b1;
        if (i < arrayList.size()) {
            return (vo5) arrayList.get(i);
        }
        return null;
    }

    public final boolean H(pkf pkfVar, vo5 vo5Var, vo5 vo5Var2, boolean z) {
        ad7 ad7Var;
        ad7 ad7Var2;
        if (vo5Var != null && vo5Var2 != null && this.g1 == 0) {
            vo5 vo5Var3 = this.T0;
            ArrayList arrayList = this.b1;
            if (vo5Var3 == null || vo5Var3.f.local_id != vo5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                vu8 vu8Var = this.H0;
                if (!isEmpty) {
                    this.T0 = vo5Var;
                    if (z && (ad7Var2 = this.W0) != null) {
                        ad7Var2.f();
                        this.W0.b(getCurrentItem() - (vu8Var != null ? vu8Var.j() : 0), true);
                    }
                    return true;
                }
                if (z && (ad7Var = this.W0) != null) {
                    ad7Var.f();
                    this.W0.b(getCurrentItem() - (vu8Var != null ? vu8Var.j() : 0), true);
                }
            }
            if (arrayList.isEmpty()) {
                this.T0 = vo5Var;
                this.U0 = vo5Var2;
                this.V0 = pkfVar;
                this.Y0.add(null);
                this.X0.add(null);
                arrayList.add(vo5Var);
                this.c1.add(vo5Var2);
                this.d1.add(pkfVar);
                this.a1.add(null);
                this.Z0.add(null);
                this.e1.add(-1);
                this.f1.add(null);
                getAdapter().g();
                L();
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        int realPosition = getRealPosition();
        if (this.m1) {
            if (realPosition == 0) {
                return false;
            }
            realPosition--;
        }
        if (realPosition < 0) {
            return false;
        }
        ArrayList arrayList = this.a1;
        return realPosition < arrayList.size() && arrayList.get(realPosition) != null;
    }

    public final boolean J() {
        vf0 currentItemView;
        if (this.a1.get(this.m1 ? getRealPosition() - 1 : getRealPosition()) == null || (currentItemView = getCurrentItemView()) == null) {
            return false;
        }
        tn l = currentItemView.getImageReceiver().l();
        return l == null || !l.s();
    }

    public final void K() {
        this.t1 = null;
        int i = this.P0;
        jq7.f(i).n(this, jq7.d0);
        jq7.f(i).n(this, jq7.a2);
        jq7 f = jq7.f(i);
        int i2 = jq7.Z1;
        f.n(this, i2);
        jq7.f(i).n(this, i2);
        jq7.f(i).n(this, jq7.e0);
        jq7.f(i).n(this, jq7.k3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof vf0) {
                vf0 vf0Var = (vf0) childAt;
                if (vf0Var.getImageReceiver().q0 != null) {
                    Drawable s = vf0Var.getImageReceiver().s();
                    if (s instanceof tn) {
                        ((tn) s).w(vf0Var);
                    }
                }
            }
        }
    }

    public final void L() {
        x(this.H0.j(), false);
    }

    public final void M(long j, boolean z) {
        if (this.I0 == j && !z) {
            L();
            return;
        }
        this.j1 = true;
        this.X0.clear();
        this.Y0.clear();
        this.Z0.clear();
        this.a1.clear();
        this.b1.clear();
        this.c1.clear();
        this.e1.clear();
        this.f1.clear();
        this.H0.g();
        x(0, false);
        this.s1 = 0;
        this.O0 = null;
        this.T0 = null;
        this.I0 = j;
        ad7 W0 = rd7.w1(this.P0).W0(j);
        this.W0 = W0;
        W0.h.getMessagesStorage().a.b(new yc7(W0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.q1 = i;
        this.r1 = i2;
        vu8 vu8Var = this.H0;
        if (vu8Var != null) {
            ArrayList arrayList = vu8Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((tu8) arrayList.get(i3)).c != null) {
                    ru8 ru8Var = ((tu8) arrayList.get(i3)).c;
                    int i4 = this.q1;
                    int i5 = this.r1;
                    ru8Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(vo5 vo5Var, float f) {
        if (vo5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.b1;
                if (i >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i) == vo5Var) {
                    this.f1.set(i, Float.valueOf(f));
                    SparseArray sparseArray = this.h1;
                    if (sparseArray.get(i) != null) {
                        ((RadialProgress2) sparseArray.get(i)).n(true, f);
                    }
                } else {
                    i++;
                }
            }
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                getChildAt(i2).invalidate();
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ad7 ad7Var;
        w8d w8dVar;
        ArrayList arrayList;
        vo5 vo5Var;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        vo5 vo5Var2;
        Integer num;
        ArrayList<qnc> arrayList4;
        boolean z3;
        w8d w8dVar2;
        boolean z4;
        int i5;
        boolean z5;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i6 = jq7.k3;
        ArrayList arrayList5 = this.Y0;
        ArrayList arrayList6 = this.X0;
        if (i != i6) {
            int i7 = jq7.a2;
            SparseArray sparseArray = this.h1;
            if (i == i7) {
                String str = (String) objArr[0];
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    String str2 = (String) arrayList6.get(i8);
                    if (str2 == null) {
                        str2 = (String) arrayList5.get(i8);
                    }
                    if (str2 != null && TextUtils.equals(str, str2)) {
                        RadialProgress2 radialProgress2 = (RadialProgress2) sparseArray.get(i8);
                        if (radialProgress2 != null) {
                            radialProgress2.n(true, 1.0f);
                        }
                        invalidate();
                    }
                }
                return;
            }
            if (i != jq7.Z1) {
                if (i == jq7.e0 && this.g1 == 0 && (ad7Var = this.W0) != null) {
                    ad7Var.f();
                    ad7 ad7Var2 = this.W0;
                    int currentItem = getCurrentItem();
                    vu8 vu8Var = this.H0;
                    ad7Var2.b(currentItem - (vu8Var != null ? vu8Var.j() : 0), true);
                    return;
                }
                return;
            }
            String str3 = (String) objArr[0];
            for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                String str4 = (String) arrayList6.get(i9);
                if (str4 == null) {
                    str4 = (String) arrayList5.get(i9);
                }
                if (str4 != null && TextUtils.equals(str3, str4)) {
                    RadialProgress2 radialProgress22 = (RadialProgress2) sparseArray.get(i9);
                    if (radialProgress22 != null) {
                        radialProgress22.n(true, Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue()));
                    }
                    invalidate();
                }
            }
            return;
        }
        ad7 ad7Var3 = (ad7) objArr[0];
        if (this.W0 == ad7Var3) {
            ArrayList arrayList7 = new ArrayList(ad7Var3.b);
            if (arrayList7.isEmpty() && ad7Var3.c) {
                return;
            }
            this.n1 = -1;
            this.o1 = -1;
            int i10 = this.P0;
            w8d b2 = rd7.w1(i10).b2(Long.valueOf(this.I0));
            x8d c2 = rd7.w1(i10).c2(this.I0);
            if (c2 != null && (photo = c2.personal_photo) != null) {
                arrayList7.add(0, photo);
                this.n1 = 0;
            }
            if (b2 != null && b2.self && hif.s(c2)) {
                arrayList7.add(c2.fallback_photo);
                this.o1 = arrayList7.size() - 1;
            }
            arrayList5.clear();
            arrayList6.clear();
            ArrayList arrayList8 = this.b1;
            arrayList8.clear();
            ArrayList arrayList9 = this.a1;
            arrayList9.clear();
            ArrayList arrayList10 = this.c1;
            arrayList10.clear();
            ArrayList arrayList11 = this.d1;
            arrayList11.clear();
            ArrayList arrayList12 = this.Z0;
            arrayList12.clear();
            ArrayList arrayList13 = this.e1;
            arrayList13.clear();
            ArrayList arrayList14 = this.f1;
            arrayList14.clear();
            if (pth.y(this.I0)) {
                jlb O0 = rd7.w1(i10).O0(Long.valueOf(-this.I0));
                vo5Var = vo5.m(i10, 0, O0);
                arrayList = arrayList8;
                if (vo5Var != null) {
                    arrayList.add(vo5Var);
                    w8dVar = b2;
                    arrayList10.add(vo5.m(i10, 1, O0));
                    arrayList11.add(null);
                    arrayList5.add(null);
                    nlb nlbVar = this.J0;
                    if (nlbVar == null || !sc4.X(vo5Var.f, nlbVar.chat_photo)) {
                        z5 = false;
                        arrayList12.add(null);
                        arrayList6.add(null);
                        arrayList9.add(null);
                    } else {
                        arrayList12.add(this.J0.chat_photo);
                        if (this.J0.chat_photo.video_sizes.isEmpty()) {
                            z5 = false;
                            arrayList9.add(null);
                            arrayList6.add(null);
                        } else {
                            hbd z6 = sc4.z(1000, this.J0.chat_photo.video_sizes);
                            arrayList9.add(vo5.i(z6, this.J0.chat_photo));
                            z5 = false;
                            arrayList6.add(sc4.t(null, z6));
                        }
                    }
                    arrayList13.add(num2);
                    arrayList14.add(z5);
                } else {
                    w8dVar = b2;
                }
            } else {
                w8dVar = b2;
                arrayList = arrayList8;
                vo5Var = null;
            }
            int i11 = 0;
            while (true) {
                int size = arrayList7.size();
                i3 = i10;
                z = this.N0;
                if (i11 >= size) {
                    break;
                }
                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList7.get(i11);
                if (photo2 == null || (photo2 instanceof TLRPC.TL_photoEmpty) || (arrayList4 = photo2.sizes) == null) {
                    i4 = i11;
                    arrayList2 = arrayList7;
                    arrayList3 = arrayList14;
                    vo5Var2 = vo5Var;
                    num = num2;
                    arrayList12.add(null);
                    arrayList.add(null);
                    arrayList10.add(null);
                    arrayList11.add(null);
                    arrayList5.add(null);
                    arrayList9.add(null);
                    arrayList6.add(null);
                    arrayList13.add(num);
                    arrayList3.add(null);
                } else {
                    i4 = i11;
                    arrayList2 = arrayList7;
                    ArrayList arrayList15 = arrayList14;
                    qnc y = sc4.y(arrayList4, 50, false, null, false);
                    int size2 = photo2.sizes.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            break;
                        }
                        qnc qncVar = photo2.sizes.get(i12);
                        qnc qncVar2 = y;
                        if (qncVar instanceof znc) {
                            y = qncVar;
                            break;
                        } else {
                            i12++;
                            y = qncVar2;
                        }
                    }
                    if (vo5Var != null) {
                        int size3 = photo2.sizes.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            TLRPC.FileLocation fileLocation = photo2.sizes.get(i13).location;
                            int i14 = size3;
                            if (fileLocation != null) {
                                int i15 = fileLocation.local_id;
                                i5 = i13;
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vo5Var.f;
                                vo5Var2 = vo5Var;
                                if (i15 == tL_fileLocationToBeDeprecated.local_id) {
                                    num = num2;
                                    if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                        arrayList12.set(0, photo2);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            arrayList9.set(0, vo5.i(sc4.z(1000, photo2.video_sizes), photo2));
                                        }
                                        arrayList3 = arrayList15;
                                    } else {
                                        i13 = i5 + 1;
                                        num2 = num;
                                        size3 = i14;
                                        vo5Var = vo5Var2;
                                    }
                                }
                            } else {
                                i5 = i13;
                                vo5Var2 = vo5Var;
                            }
                            num = num2;
                            i13 = i5 + 1;
                            num2 = num;
                            size3 = i14;
                            vo5Var = vo5Var2;
                        }
                    }
                    vo5Var2 = vo5Var;
                    num = num2;
                    qnc y2 = sc4.y(photo2.sizes, 640, false, null, false);
                    if (y2 != null) {
                        int i16 = photo2.dc_id;
                        if (i16 != 0) {
                            TLRPC.FileLocation fileLocation2 = y2.location;
                            fileLocation2.dc_id = i16;
                            fileLocation2.file_reference = photo2.file_reference;
                        }
                        vo5 h = vo5.h(y2, photo2);
                        if (h != null) {
                            vo5 vo5Var3 = this.T0;
                            if (vo5Var3 == null || vo5Var3.s != h.s || z || this.I0 == yhf.h(i3).e()) {
                                w8d w8dVar3 = w8dVar;
                                arrayList.add(h);
                                arrayList5.add(sc4.t(null, y instanceof znc ? y2 : y));
                                arrayList10.add(vo5.h(y, photo2));
                                if (photo2.video_sizes.isEmpty()) {
                                    w8dVar = w8dVar3;
                                    z3 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                    arrayList11.add(null);
                                } else {
                                    hbd z7 = sc4.z(1000, photo2.video_sizes);
                                    hbd U = sc4.U(photo2);
                                    if (U != null) {
                                        w8dVar = w8dVar3;
                                        arrayList11.add(new pkf(U, w8dVar3 != null && w8dVar3.premium, 2));
                                        z3 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        w8dVar = w8dVar3;
                                        z3 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(vo5.i(z7, photo2));
                                        arrayList6.add(sc4.t(null, z7));
                                    }
                                }
                                arrayList12.add(photo2);
                                arrayList13.add(Integer.valueOf(y2.size));
                                arrayList3 = arrayList15;
                                arrayList3.add(z3);
                            } else {
                                arrayList5.add(null);
                                arrayList.add(this.T0);
                                vo5 vo5Var4 = this.U0;
                                if (vo5Var4 == null) {
                                    vo5Var4 = vo5.h(y, photo2);
                                }
                                arrayList10.add(vo5Var4);
                                if (photo2.video_sizes.isEmpty()) {
                                    w8dVar2 = w8dVar;
                                    z4 = false;
                                    arrayList11.add(this.V0);
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                } else {
                                    hbd z8 = sc4.z(1000, photo2.video_sizes);
                                    hbd U2 = sc4.U(photo2);
                                    if (U2 != null) {
                                        w8dVar2 = w8dVar;
                                        arrayList11.add(new pkf(U2, w8dVar != null && w8dVar2.premium, 2));
                                        z4 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        w8dVar2 = w8dVar;
                                        z4 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(vo5.i(z8, photo2));
                                        arrayList6.add(sc4.t(null, z8));
                                    }
                                }
                                arrayList12.add(z4);
                                arrayList13.add(num);
                                arrayList3 = arrayList15;
                                arrayList3.add(z4);
                                w8dVar = w8dVar2;
                            }
                        }
                    }
                    arrayList3 = arrayList15;
                }
                i11 = i4 + 1;
                arrayList14 = arrayList3;
                num2 = num;
                i10 = i3;
                arrayList7 = arrayList2;
                vo5Var = vo5Var2;
            }
            int size4 = arrayList10.size();
            if (size4 > 1) {
                int i17 = 0;
                while (true) {
                    if (i17 >= (size4 > 2 ? 2 : 1)) {
                        break;
                    }
                    sc4.I(i3).Y((vo5) arrayList10.get(i17 == 0 ? 1 : size4 - 1), null, null, 0, 1);
                    i17++;
                }
            }
            getAdapter().g();
            boolean z9 = this.L0;
            if (z) {
                if (!z9 || this.j1) {
                    L();
                }
            } else if (!z9 || this.j1) {
                L();
                getAdapter().g();
                B(0.0f, getRealPosition());
            }
            if (this.o1 >= 0 || this.n1 >= 0) {
                z2 = false;
            } else {
                z2 = false;
                B(0.0f, 0);
            }
            this.j1 = z2;
            su8 su8Var = this.K0;
            if (su8Var != null) {
                su8Var.c();
            }
            vo5 vo5Var5 = this.u1;
            if (vo5Var5 != null) {
                A(vo5Var5, this.v1);
            }
        }
    }

    public ou8 getBlurDrawer() {
        return this.t1;
    }

    public float getCurrentItemProgress() {
        tn l;
        vf0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (l = currentItemView.getImageReceiver().l()) == null) {
            return 0.0f;
        }
        return l.n();
    }

    public vf0 getCurrentItemView() {
        vu8 vu8Var = this.H0;
        if (vu8Var == null) {
            return null;
        }
        ArrayList arrayList = vu8Var.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((tu8) arrayList.get(getCurrentItem())).c;
    }

    public long getDialogId() {
        return this.I0;
    }

    public int getRealCount() {
        int size = this.Z0.size();
        return this.m1 ? size + 1 : size;
    }

    public int getRealPosition() {
        return this.H0.k(getCurrentItem());
    }

    @Override // drf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.G0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // drf, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ou8 ou8Var = this.t1;
        if (ou8Var != null) {
            ou8Var.setTranslationY(getHeight() - this.t1.getMeasuredHeight());
        }
    }

    @Override // drf, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ou8 ou8Var = this.t1;
        if (ou8Var != null) {
            ou8Var.K = true;
            ou8Var.postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0169, code lost:
    
        if (r0 > r5) goto L84;
     */
    @Override // drf, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        vu8 vu8Var = this.H0;
        if (vu8Var != null) {
            a89 a89Var = this.G0;
            if (a89Var.getScrollState() != 0 && !this.E0 && this.F0) {
                this.F0 = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return false;
            }
            int action = motionEvent.getAction();
            sg8 sg8Var = this.l1;
            su8 su8Var = this.K0;
            if (sg8Var != null && getCurrentItemView() != null) {
                if (action != 0 && this.M0) {
                    sg8 sg8Var2 = this.l1;
                    if (!sg8Var2.n) {
                        sg8Var2.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0), this, getCurrentItemView().getImageReceiver(), null, 0);
                    }
                }
                if (this.l1.b(motionEvent, this, getCurrentItemView().getImageReceiver(), null, 0)) {
                    if (!this.M0) {
                        this.M0 = true;
                        if (su8Var != null) {
                            su8Var.a();
                        }
                    }
                    return true;
                }
            }
            PointF pointF = this.B0;
            if (action == 0) {
                this.E0 = true;
                this.F0 = true;
                this.L0 = true;
                pointF.set(motionEvent.getX(), motionEvent.getY());
                if (vu8Var.c.size() > 1 && su8Var != null) {
                    su8Var.b(motionEvent.getX() < ((float) getWidth()) / 3.0f);
                }
                this.M0 = false;
            } else if (action == 1) {
                if (!this.M0) {
                    int realCount = getRealCount();
                    int currentItem = getCurrentItem();
                    if (realCount > 1) {
                        if (motionEvent.getX() > getWidth() / 3.0f) {
                            i = vu8Var.j();
                            int i2 = currentItem + 1;
                            if (i2 < realCount + i) {
                                i = i2;
                            }
                        } else {
                            int i3 = (-1) + currentItem;
                            i = i3 < vu8Var.j() ? (realCount + r0) - 1 : i3;
                        }
                        if (su8Var != null) {
                            su8Var.a();
                        }
                        x(i, false);
                    }
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - pointF.x;
                float y = motionEvent.getY() - pointF.y;
                float abs = Math.abs(y);
                float f = this.C0;
                boolean z = abs >= f || Math.abs(x) >= f;
                if (z) {
                    this.M0 = true;
                    if (su8Var != null) {
                        su8Var.a();
                    }
                }
                if (this.F0) {
                    if (this.E0) {
                        if (z) {
                            if (Math.abs(y) > Math.abs(x)) {
                                this.F0 = false;
                                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                                obtain2.setAction(3);
                                super.onTouchEvent(obtain2);
                                obtain2.recycle();
                            } else {
                                this.E0 = false;
                                MotionEvent obtain3 = MotionEvent.obtain(motionEvent);
                                obtain3.setAction(3);
                                a89Var.onTouchEvent(obtain3);
                                obtain3.recycle();
                            }
                        }
                    } else if (!canScrollHorizontally(-1)) {
                    }
                }
            }
            boolean onTouchEvent = this.E0 ? a89Var.onTouchEvent(motionEvent) : false;
            if (this.F0) {
                try {
                    onTouchEvent |= super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
            if (action == 1 || action == 3) {
                this.E0 = false;
                this.F0 = false;
            }
            return onTouchEvent;
        }
        return false;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        ou8 ou8Var = this.t1;
        if (ou8Var != null) {
            ou8Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(tn tnVar) {
        vu8 vu8Var;
        if (tnVar == null || (vu8Var = this.H0) == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof vf0) && vu8Var.k(vu8Var.d.indexOf(childAt)) == 0) {
                vf0 vf0Var = (vf0) childAt;
                tn l = vf0Var.getImageReceiver().l();
                if (l != tnVar) {
                    if (l != null) {
                        l.w(vf0Var);
                    }
                    vf0Var.setImageDrawable(tnVar);
                    tnVar.f(this);
                    tnVar.V = true;
                }
            }
        }
    }

    public void setChatInfo(nlb nlbVar) {
        this.J0 = nlbVar;
        ArrayList arrayList = this.Z0;
        if (arrayList.isEmpty() || arrayList.get(0) != null || this.J0 == null) {
            return;
        }
        ArrayList arrayList2 = this.b1;
        if (arrayList2.get(0) == null || !sc4.X(((vo5) arrayList2.get(0)).f, this.J0.chat_photo)) {
            return;
        }
        arrayList.set(0, this.J0.chat_photo);
        boolean isEmpty = this.J0.chat_photo.video_sizes.isEmpty();
        ArrayList arrayList3 = this.X0;
        ArrayList arrayList4 = this.a1;
        if (isEmpty) {
            arrayList4.set(0, null);
            arrayList3.add(0, null);
        } else {
            hbd z = sc4.z(1000, this.J0.chat_photo.video_sizes);
            arrayList4.set(0, vo5.i(z, this.J0.chat_photo));
            arrayList3.set(0, sc4.t(null, z));
            su8 su8Var = this.K0;
            if (su8Var != null) {
                su8Var.c();
            }
        }
        this.f1.set(0, null);
        this.H0.g();
    }

    public void setCreateThumbFromParent(boolean z) {
        this.i1 = z;
    }

    public void setData(long j) {
        M(j, false);
    }

    public void setHasActiveVideo(boolean z) {
        this.m1 = z;
    }

    public void setImagesLayerNum(int i) {
        this.p1 = i;
    }

    public void setInvalidateWithParent(boolean z) {
        this.k1 = z;
    }

    public void setParentAvatarImage(vf0 vf0Var) {
        vu8 vu8Var = this.H0;
        if (vu8Var != null) {
            vu8Var.g = vf0Var;
        }
    }

    public void setPinchToZoomHelper(sg8 sg8Var) {
        this.l1 = sg8Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ou8 ou8Var = this.t1;
        if (ou8Var != null) {
            ou8Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public wu8(Activity activity, a aVar, a89 a89Var, nd0 nd0Var) {
        super(activity);
        this.B0 = new PointF();
        this.E0 = true;
        this.F0 = true;
        int i = yhf.w0;
        this.P0 = i;
        this.Q0 = new Path();
        this.R0 = new RectF();
        this.S0 = new float[8];
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.d1 = new ArrayList();
        this.e1 = new ArrayList();
        this.f1 = new ArrayList();
        this.h1 = new SparseArray();
        this.i1 = true;
        this.n1 = -1;
        this.o1 = -1;
        setOffscreenPageLimit(2);
        this.t1 = null;
        this.N0 = false;
        this.G0 = a89Var;
        ConnectionsManager.generateClassGuid();
        this.D0 = aVar;
        this.C0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.K0 = nd0Var;
        b(new pu8(this));
        vu8 vu8Var = new vu8(this, getContext(), null);
        this.H0 = vu8Var;
        setAdapter((th2) vu8Var);
        jq7.f(i).b(this, jq7.d0);
        jq7.f(i).b(this, jq7.a2);
        jq7.f(i).b(this, jq7.Z1);
        jq7.f(i).b(this, jq7.e0);
        jq7.f(i).b(this, jq7.k3);
        this.W0 = null;
    }
}
