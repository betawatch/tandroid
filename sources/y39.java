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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class y39 extends rk2 implements tw7 {
    public final a A0;
    public boolean B0;
    public boolean C0;
    public final bi9 D0;
    public final x39 E0;
    public long F0;
    public TLRPC.ChatFull G0;
    public final u39 H0;
    public boolean I0;
    public boolean J0;
    public final boolean K0;
    public gu5 L0;
    public final int M0;
    Path N0;
    public final RectF O0;
    public final float[] P0;
    public gu5 Q0;
    public gu5 R0;
    public vqc S0;
    public yj7 T0;
    public final ArrayList U0;
    public final ArrayList V0;
    public final ArrayList W0;
    public final ArrayList X0;
    public final ArrayList Y0;
    public final ArrayList Z0;
    public final ArrayList a1;
    public final ArrayList b1;
    public final ArrayList c1;
    public int d1;
    public final SparseArray e1;
    public boolean f1;
    public boolean g1;
    public boolean h1;
    public qo8 i1;
    public boolean j1;
    public int k1;
    public int l1;
    public int m1;
    public int n1;
    public int o1;
    public int p1;
    public p39 q1;
    public gu5 r1;
    public gu5 s1;
    public final PointF y0;
    public final int z0;

    public y39(Context context, long j, a aVar, q09 q09Var, z09 z09Var, u39 u39Var, p39 p39Var) {
        super(context);
        this.y0 = new PointF();
        this.B0 = true;
        this.C0 = true;
        int i = znc.t0;
        this.M0 = i;
        this.N0 = new Path();
        this.O0 = new RectF();
        this.P0 = new float[8];
        this.U0 = new ArrayList();
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.e1 = new SparseArray();
        this.f1 = true;
        this.k1 = -1;
        this.l1 = -1;
        this.q1 = p39Var;
        byte b = 0;
        setPadding(0, 0, 0, p39Var == null ? 0 : p39Var.n);
        if (p39Var != null) {
            p39Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.K0 = true;
        this.F0 = j;
        this.D0 = q09Var;
        this.A0 = aVar;
        x39 x39Var = new x39(this, getContext(), z09Var);
        this.E0 = x39Var;
        setAdapter((qk2) x39Var);
        this.z0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.H0 = u39Var;
        b(new r39((a19) this));
        xw7.f(i).b(this, xw7.d0);
        xw7.f(i).b(this, xw7.a2);
        xw7.f(i).b(this, xw7.Z1);
        xw7.f(i).b(this, xw7.e0);
        xw7.f(i).b(this, xw7.k3);
        yj7 U0 = pk7.u1(i).U0(j);
        this.T0 = U0;
        U0.h.getMessagesStorage().a.b(new wj7(U0, b));
    }

    public final void A(gu5 gu5Var, gu5 gu5Var2) {
        this.Q0 = gu5Var;
        this.V0.add(0, null);
        this.U0.add(0, null);
        this.Y0.add(0, gu5Var);
        this.Z0.add(0, gu5Var2);
        this.a1.add(0, null);
        this.X0.add(0, null);
        this.W0.add(0, null);
        this.b1.add(0, -1);
        this.c1.add(0, Float.valueOf(0.0f));
        this.E0.g();
        L();
        this.r1 = gu5Var;
        this.s1 = gu5Var2;
    }

    public final void B(float f, int i) {
        int i2 = this.k1;
        float f2 = 0.0f;
        if (i2 >= 0 || this.l1 >= 0) {
            if (i2 < 0) {
                i2 = this.l1;
            }
            int k = this.E0.k(i);
            if (this.j1) {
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

    public final gu5 C(gu5 gu5Var, gu5 gu5Var2) {
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (gu5Var == null) {
            return null;
        }
        int i = 0;
        while (i < 2) {
            ArrayList arrayList = i == 0 ? this.Z0 : this.Y0;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                gu5 gu5Var3 = (gu5) arrayList.get(i2);
                if (gu5Var3 != null && (tL_fileLocationToBeDeprecated = gu5Var3.f) != null) {
                    int i3 = gu5Var3.a;
                    if (i3 == gu5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = gu5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (gu5) this.X0.get(i2);
                        }
                    }
                    if (i3 == gu5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = gu5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (gu5) this.X0.get(i2);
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

    public final gu5 D(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.Y0;
        if (i >= arrayList.size()) {
            return null;
        }
        gu5 gu5Var = (gu5) this.X0.get(i);
        return gu5Var != null ? gu5Var : (gu5) arrayList.get(i);
    }

    public final View E(int i) {
        x39 x39Var = this.E0;
        if (x39Var == null) {
            return null;
        }
        ArrayList arrayList = x39Var.c;
        if (arrayList.size() <= i || i < 0) {
            return null;
        }
        v39 v39Var = (v39) arrayList.get(i);
        w39 w39Var = v39Var.b;
        return w39Var == null ? v39Var.c : w39Var;
    }

    public final TLRPC.Photo F(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.W0;
        if (i < arrayList.size()) {
            return (TLRPC.Photo) arrayList.get(i);
        }
        return null;
    }

    public final gu5 G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.Y0;
        if (i < arrayList.size()) {
            return (gu5) arrayList.get(i);
        }
        return null;
    }

    public final boolean H(vqc vqcVar, gu5 gu5Var, gu5 gu5Var2, boolean z) {
        yj7 yj7Var;
        yj7 yj7Var2;
        if (gu5Var != null && gu5Var2 != null && this.d1 == 0) {
            gu5 gu5Var3 = this.Q0;
            ArrayList arrayList = this.Y0;
            if (gu5Var3 == null || gu5Var3.f.local_id != gu5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                x39 x39Var = this.E0;
                if (!isEmpty) {
                    this.Q0 = gu5Var;
                    if (z && (yj7Var2 = this.T0) != null) {
                        yj7Var2.f();
                        this.T0.b(getCurrentItem() - (x39Var != null ? x39Var.j() : 0), true);
                    }
                    return true;
                }
                if (z && (yj7Var = this.T0) != null) {
                    yj7Var.f();
                    this.T0.b(getCurrentItem() - (x39Var != null ? x39Var.j() : 0), true);
                }
            }
            if (arrayList.isEmpty()) {
                this.Q0 = gu5Var;
                this.R0 = gu5Var2;
                this.S0 = vqcVar;
                this.V0.add(null);
                this.U0.add(null);
                arrayList.add(gu5Var);
                this.Z0.add(gu5Var2);
                this.a1.add(vqcVar);
                this.X0.add(null);
                this.W0.add(null);
                this.b1.add(-1);
                this.c1.add(null);
                getAdapter().g();
                L();
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        int realPosition = getRealPosition();
        if (this.j1) {
            if (realPosition == 0) {
                return false;
            }
            realPosition--;
        }
        if (realPosition < 0) {
            return false;
        }
        ArrayList arrayList = this.X0;
        return realPosition < arrayList.size() && arrayList.get(realPosition) != null;
    }

    public final boolean J() {
        mf0 currentItemView;
        if (this.X0.get(this.j1 ? getRealPosition() - 1 : getRealPosition()) == null || (currentItemView = getCurrentItemView()) == null) {
            return false;
        }
        fn l = currentItemView.getImageReceiver().l();
        return l == null || !l.s();
    }

    public final void K() {
        this.q1 = null;
        int i = this.M0;
        xw7.f(i).n(this, xw7.d0);
        xw7.f(i).n(this, xw7.a2);
        xw7 f = xw7.f(i);
        int i2 = xw7.Z1;
        f.n(this, i2);
        xw7.f(i).n(this, i2);
        xw7.f(i).n(this, xw7.e0);
        xw7.f(i).n(this, xw7.k3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof mf0) {
                mf0 mf0Var = (mf0) childAt;
                if (mf0Var.getImageReceiver().n0 != null) {
                    Drawable s = mf0Var.getImageReceiver().s();
                    if (s instanceof fn) {
                        ((fn) s).w(mf0Var);
                    }
                }
            }
        }
    }

    public final void L() {
        x(this.E0.j(), false);
    }

    public final void M(long j, boolean z) {
        if (this.F0 == j && !z) {
            L();
            return;
        }
        this.g1 = true;
        this.U0.clear();
        this.V0.clear();
        this.W0.clear();
        this.X0.clear();
        this.Y0.clear();
        this.Z0.clear();
        this.b1.clear();
        this.c1.clear();
        this.E0.g();
        x(0, false);
        this.p1 = 0;
        this.L0 = null;
        this.Q0 = null;
        this.F0 = j;
        yj7 U0 = pk7.u1(this.M0).U0(j);
        this.T0 = U0;
        U0.h.getMessagesStorage().a.b(new wj7(U0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.n1 = i;
        this.o1 = i2;
        x39 x39Var = this.E0;
        if (x39Var != null) {
            ArrayList arrayList = x39Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((v39) arrayList.get(i3)).c != null) {
                    t39 t39Var = ((v39) arrayList.get(i3)).c;
                    int i4 = this.n1;
                    int i5 = this.o1;
                    t39Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(gu5 gu5Var, float f) {
        if (gu5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.Y0;
                if (i >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i) == gu5Var) {
                    this.c1.set(i, Float.valueOf(f));
                    SparseArray sparseArray = this.e1;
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

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yj7 yj7Var;
        TLRPC.User user;
        ArrayList arrayList;
        gu5 gu5Var;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        gu5 gu5Var2;
        Integer num;
        ArrayList<TLRPC.PhotoSize> arrayList4;
        boolean z3;
        TLRPC.User user2;
        boolean z4;
        int i5;
        boolean z5;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i6 = xw7.k3;
        ArrayList arrayList5 = this.V0;
        ArrayList arrayList6 = this.U0;
        if (i != i6) {
            int i7 = xw7.a2;
            SparseArray sparseArray = this.e1;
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
            if (i != xw7.Z1) {
                if (i == xw7.e0 && this.d1 == 0 && (yj7Var = this.T0) != null) {
                    yj7Var.f();
                    yj7 yj7Var2 = this.T0;
                    int currentItem = getCurrentItem();
                    x39 x39Var = this.E0;
                    yj7Var2.b(currentItem - (x39Var != null ? x39Var.j() : 0), true);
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
        yj7 yj7Var3 = (yj7) objArr[0];
        if (this.T0 == yj7Var3) {
            ArrayList arrayList7 = new ArrayList(yj7Var3.b);
            if (arrayList7.isEmpty() && yj7Var3.c) {
                return;
            }
            this.k1 = -1;
            this.l1 = -1;
            int i10 = this.M0;
            TLRPC.User Z1 = pk7.u1(i10).Z1(Long.valueOf(this.F0));
            TLRPC.UserFull a2 = pk7.u1(i10).a2(this.F0);
            if (a2 != null && (photo = a2.personal_photo) != null) {
                arrayList7.add(0, photo);
                this.k1 = 0;
            }
            if (Z1 != null && Z1.self && moc.s(a2)) {
                arrayList7.add(a2.fallback_photo);
                this.l1 = arrayList7.size() - 1;
            }
            arrayList5.clear();
            arrayList6.clear();
            ArrayList arrayList8 = this.Y0;
            arrayList8.clear();
            ArrayList arrayList9 = this.X0;
            arrayList9.clear();
            ArrayList arrayList10 = this.Z0;
            arrayList10.clear();
            ArrayList arrayList11 = this.a1;
            arrayList11.clear();
            ArrayList arrayList12 = this.W0;
            arrayList12.clear();
            ArrayList arrayList13 = this.b1;
            arrayList13.clear();
            ArrayList arrayList14 = this.c1;
            arrayList14.clear();
            if (qi3.y(this.F0)) {
                TLRPC.Chat M0 = pk7.u1(i10).M0(Long.valueOf(-this.F0));
                gu5Var = gu5.m(i10, 0, M0);
                arrayList = arrayList8;
                if (gu5Var != null) {
                    arrayList.add(gu5Var);
                    user = Z1;
                    arrayList10.add(gu5.m(i10, 1, M0));
                    arrayList11.add(null);
                    arrayList5.add(null);
                    TLRPC.ChatFull chatFull = this.G0;
                    if (chatFull == null || !uf4.X(gu5Var.f, chatFull.chat_photo)) {
                        z5 = false;
                        arrayList12.add(null);
                        arrayList6.add(null);
                        arrayList9.add(null);
                    } else {
                        arrayList12.add(this.G0.chat_photo);
                        if (this.G0.chat_photo.video_sizes.isEmpty()) {
                            z5 = false;
                            arrayList9.add(null);
                            arrayList6.add(null);
                        } else {
                            TLRPC.VideoSize z6 = uf4.z(1000, this.G0.chat_photo.video_sizes);
                            arrayList9.add(gu5.j(z6, this.G0.chat_photo));
                            z5 = false;
                            arrayList6.add(uf4.t(null, z6));
                        }
                    }
                    arrayList13.add(num2);
                    arrayList14.add(z5);
                } else {
                    user = Z1;
                }
            } else {
                user = Z1;
                arrayList = arrayList8;
                gu5Var = null;
            }
            int i11 = 0;
            while (true) {
                int size = arrayList7.size();
                i3 = i10;
                z = this.K0;
                if (i11 >= size) {
                    break;
                }
                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList7.get(i11);
                if (photo2 == null || (photo2 instanceof TLRPC.TL_photoEmpty) || (arrayList4 = photo2.sizes) == null) {
                    i4 = i11;
                    arrayList2 = arrayList7;
                    arrayList3 = arrayList14;
                    gu5Var2 = gu5Var;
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
                    TLRPC.PhotoSize y = uf4.y(arrayList4, 50, false, null, false);
                    int size2 = photo2.sizes.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            break;
                        }
                        TLRPC.PhotoSize photoSize = photo2.sizes.get(i12);
                        TLRPC.PhotoSize photoSize2 = y;
                        if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                            y = photoSize;
                            break;
                        } else {
                            i12++;
                            y = photoSize2;
                        }
                    }
                    if (gu5Var != null) {
                        int size3 = photo2.sizes.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            TLRPC.FileLocation fileLocation = photo2.sizes.get(i13).location;
                            int i14 = size3;
                            if (fileLocation != null) {
                                int i15 = fileLocation.local_id;
                                i5 = i13;
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = gu5Var.f;
                                gu5Var2 = gu5Var;
                                if (i15 == tL_fileLocationToBeDeprecated.local_id) {
                                    num = num2;
                                    if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                        arrayList12.set(0, photo2);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            arrayList9.set(0, gu5.j(uf4.z(1000, photo2.video_sizes), photo2));
                                        }
                                        arrayList3 = arrayList15;
                                    } else {
                                        i13 = i5 + 1;
                                        num2 = num;
                                        size3 = i14;
                                        gu5Var = gu5Var2;
                                    }
                                }
                            } else {
                                i5 = i13;
                                gu5Var2 = gu5Var;
                            }
                            num = num2;
                            i13 = i5 + 1;
                            num2 = num;
                            size3 = i14;
                            gu5Var = gu5Var2;
                        }
                    }
                    gu5Var2 = gu5Var;
                    num = num2;
                    TLRPC.PhotoSize y2 = uf4.y(photo2.sizes, 640, false, null, false);
                    if (y2 != null) {
                        int i16 = photo2.dc_id;
                        if (i16 != 0) {
                            TLRPC.FileLocation fileLocation2 = y2.location;
                            fileLocation2.dc_id = i16;
                            fileLocation2.file_reference = photo2.file_reference;
                        }
                        gu5 i17 = gu5.i(y2, photo2);
                        if (i17 != null) {
                            gu5 gu5Var3 = this.Q0;
                            if (gu5Var3 == null || gu5Var3.s != i17.s || z || this.F0 == znc.h(i3).e()) {
                                TLRPC.User user3 = user;
                                arrayList.add(i17);
                                arrayList5.add(uf4.t(null, y instanceof TLRPC.TL_photoStrippedSize ? y2 : y));
                                arrayList10.add(gu5.i(y, photo2));
                                if (photo2.video_sizes.isEmpty()) {
                                    user = user3;
                                    z3 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                    arrayList11.add(null);
                                } else {
                                    TLRPC.VideoSize z7 = uf4.z(1000, photo2.video_sizes);
                                    TLRPC.VideoSize U = uf4.U(photo2);
                                    if (U != null) {
                                        user = user3;
                                        arrayList11.add(new vqc(U, user3 != null && user3.premium, 2));
                                        z3 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user = user3;
                                        z3 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(gu5.j(z7, photo2));
                                        arrayList6.add(uf4.t(null, z7));
                                    }
                                }
                                arrayList12.add(photo2);
                                arrayList13.add(Integer.valueOf(y2.size));
                                arrayList3 = arrayList15;
                                arrayList3.add(z3);
                            } else {
                                arrayList5.add(null);
                                arrayList.add(this.Q0);
                                gu5 gu5Var4 = this.R0;
                                if (gu5Var4 == null) {
                                    gu5Var4 = gu5.i(y, photo2);
                                }
                                arrayList10.add(gu5Var4);
                                if (photo2.video_sizes.isEmpty()) {
                                    user2 = user;
                                    z4 = false;
                                    arrayList11.add(this.S0);
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                } else {
                                    TLRPC.VideoSize z8 = uf4.z(1000, photo2.video_sizes);
                                    TLRPC.VideoSize U2 = uf4.U(photo2);
                                    if (U2 != null) {
                                        user2 = user;
                                        arrayList11.add(new vqc(U2, user != null && user2.premium, 2));
                                        z4 = false;
                                        arrayList9.add(null);
                                        arrayList6.add(null);
                                    } else {
                                        user2 = user;
                                        z4 = false;
                                        arrayList11.add(null);
                                        arrayList9.add(gu5.j(z8, photo2));
                                        arrayList6.add(uf4.t(null, z8));
                                    }
                                }
                                arrayList12.add(z4);
                                arrayList13.add(num);
                                arrayList3 = arrayList15;
                                arrayList3.add(z4);
                                user = user2;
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
                gu5Var = gu5Var2;
            }
            int size4 = arrayList10.size();
            if (size4 > 1) {
                int i18 = 0;
                while (true) {
                    if (i18 >= (size4 > 2 ? 2 : 1)) {
                        break;
                    }
                    uf4.I(i3).Y((gu5) arrayList10.get(i18 == 0 ? 1 : size4 - 1), null, null, 0, 1);
                    i18++;
                }
            }
            getAdapter().g();
            boolean z9 = this.I0;
            if (z) {
                if (!z9 || this.g1) {
                    L();
                }
            } else if (!z9 || this.g1) {
                L();
                getAdapter().g();
                B(0.0f, getRealPosition());
            }
            if (this.l1 >= 0 || this.k1 >= 0) {
                z2 = false;
            } else {
                z2 = false;
                B(0.0f, 0);
            }
            this.g1 = z2;
            u39 u39Var = this.H0;
            if (u39Var != null) {
                u39Var.c();
            }
            gu5 gu5Var5 = this.r1;
            if (gu5Var5 != null) {
                A(gu5Var5, this.s1);
            }
        }
    }

    public p39 getBlurDrawer() {
        return this.q1;
    }

    public float getCurrentItemProgress() {
        fn l;
        mf0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (l = currentItemView.getImageReceiver().l()) == null) {
            return 0.0f;
        }
        return l.n();
    }

    public mf0 getCurrentItemView() {
        x39 x39Var = this.E0;
        if (x39Var == null) {
            return null;
        }
        ArrayList arrayList = x39Var.c;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((v39) arrayList.get(getCurrentItem())).c;
    }

    public long getDialogId() {
        return this.F0;
    }

    public int getRealCount() {
        int size = this.W0.size();
        return this.j1 ? size + 1 : size;
    }

    public int getRealPosition() {
        return this.E0.k(getCurrentItem());
    }

    @Override // yvc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.D0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // yvc, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        p39 p39Var = this.q1;
        if (p39Var != null) {
            p39Var.setTranslationY(getHeight() - this.q1.getMeasuredHeight());
        }
    }

    @Override // yvc, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        p39 p39Var = this.q1;
        if (p39Var != null) {
            p39Var.H = true;
            p39Var.postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:98:0x0169, code lost:
    
        if (r0 > r5) goto L84;
     */
    @Override // yvc, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        x39 x39Var = this.E0;
        if (x39Var != null) {
            bi9 bi9Var = this.D0;
            if (bi9Var.getScrollState() != 0 && !this.B0 && this.C0) {
                this.C0 = false;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return false;
            }
            int action = motionEvent.getAction();
            qo8 qo8Var = this.i1;
            u39 u39Var = this.H0;
            if (qo8Var != null && getCurrentItemView() != null) {
                if (action != 0 && this.J0) {
                    qo8 qo8Var2 = this.i1;
                    if (!qo8Var2.n) {
                        qo8Var2.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0), this, getCurrentItemView().getImageReceiver(), null, 0);
                    }
                }
                if (this.i1.b(motionEvent, this, getCurrentItemView().getImageReceiver(), null, 0)) {
                    if (!this.J0) {
                        this.J0 = true;
                        if (u39Var != null) {
                            u39Var.a();
                        }
                    }
                    return true;
                }
            }
            PointF pointF = this.y0;
            if (action == 0) {
                this.B0 = true;
                this.C0 = true;
                this.I0 = true;
                pointF.set(motionEvent.getX(), motionEvent.getY());
                if (x39Var.c.size() > 1 && u39Var != null) {
                    u39Var.b(motionEvent.getX() < ((float) getWidth()) / 3.0f);
                }
                this.J0 = false;
            } else if (action == 1) {
                if (!this.J0) {
                    int realCount = getRealCount();
                    int currentItem = getCurrentItem();
                    if (realCount > 1) {
                        if (motionEvent.getX() > getWidth() / 3.0f) {
                            i = x39Var.j();
                            int i2 = currentItem + 1;
                            if (i2 < realCount + i) {
                                i = i2;
                            }
                        } else {
                            int i3 = (-1) + currentItem;
                            i = i3 < x39Var.j() ? (realCount + r0) - 1 : i3;
                        }
                        if (u39Var != null) {
                            u39Var.a();
                        }
                        x(i, false);
                    }
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - pointF.x;
                float y = motionEvent.getY() - pointF.y;
                float abs = Math.abs(y);
                float f = this.z0;
                boolean z = abs >= f || Math.abs(x) >= f;
                if (z) {
                    this.J0 = true;
                    if (u39Var != null) {
                        u39Var.a();
                    }
                }
                if (this.C0) {
                    if (this.B0) {
                        if (z) {
                            if (Math.abs(y) > Math.abs(x)) {
                                this.C0 = false;
                                MotionEvent obtain2 = MotionEvent.obtain(motionEvent);
                                obtain2.setAction(3);
                                super.onTouchEvent(obtain2);
                                obtain2.recycle();
                            } else {
                                this.B0 = false;
                                MotionEvent obtain3 = MotionEvent.obtain(motionEvent);
                                obtain3.setAction(3);
                                bi9Var.onTouchEvent(obtain3);
                                obtain3.recycle();
                            }
                        }
                    } else if (!canScrollHorizontally(-1)) {
                    }
                }
            }
            boolean onTouchEvent = this.B0 ? bi9Var.onTouchEvent(motionEvent) : false;
            if (this.C0) {
                try {
                    onTouchEvent |= super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            if (action == 1 || action == 3) {
                this.B0 = false;
                this.C0 = false;
            }
            return onTouchEvent;
        }
        return false;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        p39 p39Var = this.q1;
        if (p39Var != null) {
            p39Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(fn fnVar) {
        x39 x39Var;
        if (fnVar == null || (x39Var = this.E0) == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof mf0) && x39Var.k(x39Var.d.indexOf(childAt)) == 0) {
                mf0 mf0Var = (mf0) childAt;
                fn l = mf0Var.getImageReceiver().l();
                if (l != fnVar) {
                    if (l != null) {
                        l.w(mf0Var);
                    }
                    mf0Var.setImageDrawable(fnVar);
                    fnVar.f(this);
                    fnVar.S = true;
                }
            }
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.G0 = chatFull;
        ArrayList arrayList = this.W0;
        if (arrayList.isEmpty() || arrayList.get(0) != null || this.G0 == null) {
            return;
        }
        ArrayList arrayList2 = this.Y0;
        if (arrayList2.get(0) == null || !uf4.X(((gu5) arrayList2.get(0)).f, this.G0.chat_photo)) {
            return;
        }
        arrayList.set(0, this.G0.chat_photo);
        boolean isEmpty = this.G0.chat_photo.video_sizes.isEmpty();
        ArrayList arrayList3 = this.U0;
        ArrayList arrayList4 = this.X0;
        if (isEmpty) {
            arrayList4.set(0, null);
            arrayList3.add(0, null);
        } else {
            TLRPC.VideoSize z = uf4.z(1000, this.G0.chat_photo.video_sizes);
            arrayList4.set(0, gu5.j(z, this.G0.chat_photo));
            arrayList3.set(0, uf4.t(null, z));
            u39 u39Var = this.H0;
            if (u39Var != null) {
                u39Var.c();
            }
        }
        this.c1.set(0, null);
        this.E0.g();
    }

    public void setCreateThumbFromParent(boolean z) {
        this.f1 = z;
    }

    public void setData(long j) {
        M(j, false);
    }

    public void setHasActiveVideo(boolean z) {
        this.j1 = z;
    }

    public void setImagesLayerNum(int i) {
        this.m1 = i;
    }

    public void setInvalidateWithParent(boolean z) {
        this.h1 = z;
    }

    public void setParentAvatarImage(mf0 mf0Var) {
        x39 x39Var = this.E0;
        if (x39Var != null) {
            x39Var.g = mf0Var;
        }
    }

    public void setPinchToZoomHelper(qo8 qo8Var) {
        this.i1 = qo8Var;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        p39 p39Var = this.q1;
        if (p39Var != null) {
            p39Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public y39(Activity activity, a aVar, bi9 bi9Var, bd0 bd0Var) {
        super(activity);
        this.y0 = new PointF();
        this.B0 = true;
        this.C0 = true;
        int i = znc.t0;
        this.M0 = i;
        this.N0 = new Path();
        this.O0 = new RectF();
        this.P0 = new float[8];
        this.U0 = new ArrayList();
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.e1 = new SparseArray();
        this.f1 = true;
        this.k1 = -1;
        this.l1 = -1;
        setOffscreenPageLimit(2);
        this.q1 = null;
        this.K0 = false;
        this.D0 = bi9Var;
        ConnectionsManager.generateClassGuid();
        this.A0 = aVar;
        this.z0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.H0 = bd0Var;
        b(new q39(this));
        x39 x39Var = new x39(this, getContext(), null);
        this.E0 = x39Var;
        setAdapter((qk2) x39Var);
        xw7.f(i).b(this, xw7.d0);
        xw7.f(i).b(this, xw7.a2);
        xw7.f(i).b(this, xw7.Z1);
        xw7.f(i).b(this, xw7.e0);
        xw7.f(i).b(this, xw7.k3);
        this.T0 = null;
    }
}
