// default package

import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vk3 extends bi8 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ sl3 b;

    public vk3(sl3 sl3Var, boolean[] zArr) {
        this.b = sl3Var;
        this.a = zArr;
    }

    @Override // bi8, hi8
    public final CharSequence B(int i) {
        sl3 sl3Var = this.b;
        if (i < 0 || i >= sl3Var.F2.size() || !((ms6) sl3Var.F2.get(i)).b) {
            return sl3Var.E2();
        }
        return null;
    }

    @Override // bi8, hi8
    public final void C() {
        int i;
        sl3 sl3Var = this.b;
        hka hkaVar = sl3Var.I2;
        if (hkaVar != null) {
            i = ((e) sl3Var).currentAccount;
            hkaVar.i(i, sl3Var.F2);
        }
    }

    @Override // bi8, hi8
    public final int G() {
        ArrayList arrayList = this.b.F2;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // bi8, hi8
    public final boolean H() {
        return this.b.G2();
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        int i4;
        ArrayList arrayList;
        sl3 sl3Var = this.b;
        ArrayList arrayList2 = sl3Var.K2;
        if (sl3Var.D1 != null && (arrayList = sl3Var.F2) != null && !arrayList.isEmpty()) {
            ms6 ms6Var = (ms6) sl3Var.F2.get(0);
            ak3 ak3Var = sl3Var.D1;
            CharSequence charSequence = ms6Var.a;
            if (charSequence == null) {
                charSequence = "";
            }
            ak3Var.setFieldText(charSequence);
        }
        hka hkaVar = sl3Var.I2;
        if (hkaVar != null) {
            i4 = ((e) sl3Var).currentAccount;
            hkaVar.i(i4, sl3Var.F2);
        }
        if ((z && i2 == 0 && !z2) || sl3Var.E2 == null || arrayList2.isEmpty()) {
            PhotoViewer.r0().z(true, false);
            return;
        }
        sl3Var.L2 = z;
        sl3Var.M2 = i2;
        sl3Var.O2 = z2;
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            arrayList3.add(oj7.a(((Long) arrayList2.get(i5)).longValue(), 0L));
        }
        PhotoViewer.r0().z(true, false);
        sl3Var.E2.r(sl3Var, arrayList3, sl3Var.D1.getFieldText(), false, z, i2, i3, null);
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        sl3 sl3Var = this.b;
        hka hkaVar = sl3Var.I2;
        bf0 f = hkaVar != null ? hkaVar.f(i) : null;
        if (f == null) {
            return null;
        }
        int[] iArr = new int[2];
        f.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = sl3Var.I2;
        ImageReceiver imageReceiver = f.getImageReceiver();
        ii8Var.a = imageReceiver;
        ii8Var.e = imageReceiver.p();
        ii8Var.k = f.getScaleX();
        ii8Var.h = new int[]{pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f)};
        return ii8Var;
    }

    @Override // bi8, hi8
    public final long a() {
        ArrayList arrayList = this.b.K2;
        if (arrayList.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayList.get(0)).longValue();
    }

    @Override // bi8, hi8
    public final boolean b() {
        sl3 sl3Var = this.b;
        ArrayList arrayList = sl3Var.K2;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                if (!vh3.B(longValue) && sl3Var.getMessagesController().M1(longValue) <= 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // bi8, hi8
    public final CharSequence d0(int i) {
        sl3 sl3Var = this.b;
        ArrayList arrayList = sl3Var.F2;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        int size = sl3Var.F2.size();
        ArrayList arrayList2 = sl3Var.F2;
        if (size == 1) {
            return qf6.M0(((ms6) arrayList2.get(0)).b ? 2131753918 : 2131753933, null);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            if (((ms6) obj).b) {
                i2++;
            } else {
                i3++;
            }
        }
        return i2 == 0 ? qf6.G(size, "ShareSendPhotos", new Object[0]) : i3 == 0 ? qf6.G(size, "ShareSendVideos", new Object[0]) : qf6.G(size, "ShareSendItems", new Object[0]);
    }

    @Override // bi8, hi8
    public final void f(CharSequence charSequence) {
        sl3 sl3Var = this.b;
        ak3 ak3Var = sl3Var.D1;
        if (ak3Var != null) {
            ak3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = sl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ms6) obj).a = charSequence;
            }
        }
    }

    @Override // bi8, hi8
    public final boolean i() {
        TLRPC.User X1;
        sl3 sl3Var = this.b;
        ArrayList arrayList = sl3Var.K2;
        if (!arrayList.isEmpty()) {
            ah7 messagesController = sl3Var.getMessagesController();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Long l = (Long) obj;
                if (vh3.D(l.longValue()) && (X1 = messagesController.X1(l)) != null && !X1.bot && !mhc.D(X1)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // bi8, hi8
    public final hr5 k(int i) {
        hka hkaVar = this.b.I2;
        bf0 f = hkaVar != null ? hkaVar.f(i) : null;
        if (f != null) {
            return f.getImageReceiver().p();
        }
        return null;
    }

    @Override // bi8, hi8
    public final void r() {
        ak3 ak3Var;
        uc1 d0;
        PhotoViewer r0 = PhotoViewer.r0();
        CharSequence charSequence = null;
        if (r0.V0() && (d0 = r0.d0()) != null) {
            charSequence = d0.getText();
        }
        sl3 sl3Var = this.b;
        if (charSequence != null && (ak3Var = sl3Var.D1) != null) {
            ak3Var.setFieldText(charSequence);
        }
        ArrayList arrayList = sl3Var.F2;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ms6) obj).a = charSequence;
            }
        }
    }

    @Override // bi8, hi8
    public final boolean w(int i) {
        return this.a[i];
    }

    @Override // bi8, hi8
    public final int D(int i, pkc pkcVar) {
        return i;
    }
}
