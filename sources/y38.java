// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessWorkHours;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y38 extends e implements tw7 {
    public pmc a;
    public gxa b;
    public boolean c;
    public boolean d;
    public ArrayList[] e;
    public ArrayList[] f;
    public String h;
    public String n;

    public y38() {
        super(null);
        this.e = null;
        this.f = new ArrayList[]{new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList()};
    }

    public static ArrayList[] c0(ArrayList arrayList) {
        int i;
        ArrayList[] arrayListArr = new ArrayList[7];
        for (int i2 = 0; i2 < 7; i2++) {
            arrayListArr[i2] = new ArrayList();
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = (TL_account.TL_businessWeeklyOpen) arrayList.get(i3);
            int i4 = tL_businessWeeklyOpen.start_minute;
            int i5 = i4 % 1440;
            arrayListArr[(i4 / 1440) % 7].add(new x38(i5, (tL_businessWeeklyOpen.end_minute - i4) + i5));
        }
        int i6 = 0;
        while (i6 < 7) {
            int i7 = i6 * 1440;
            int i8 = i6 + 1;
            int i9 = i8 * 1440;
            int i10 = i7;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen2 = (TL_account.TL_businessWeeklyOpen) arrayList.get(i11);
                if (tL_businessWeeklyOpen2.start_minute <= i10 && (i = tL_businessWeeklyOpen2.end_minute) >= i10) {
                    i10 = i + 1;
                }
            }
            if (i10 >= i9) {
                int i12 = (i6 + 6) % 7;
                if (!arrayListArr[i12].isEmpty() && ((x38) o40.h(1, arrayListArr[i12])).b >= 1440) {
                    ((x38) o40.h(1, arrayListArr[i12])).b = 1439;
                }
                int min = Math.min((i10 - i7) - 1, 2879);
                ArrayList arrayList2 = arrayListArr[(i6 + 8) % 7];
                if (min >= 1440 && !arrayList2.isEmpty() && ((x38) arrayList2.get(0)).a < min - 1440) {
                    min = ((x38) arrayList2.get(0)).a + 1439;
                }
                arrayListArr[i6].clear();
                arrayListArr[i6].add(new x38(0, min));
            } else {
                int i13 = i8 % 7;
                if (!arrayListArr[i6].isEmpty() && !arrayListArr[i13].isEmpty()) {
                    x38 x38Var = (x38) o40.h(1, arrayListArr[i6]);
                    x38 x38Var2 = (x38) arrayListArr[i13].get(0);
                    int i14 = x38Var.b;
                    if (i14 > 1440 && i14 - 1439 == x38Var2.a) {
                        x38Var.b = 1439;
                        x38Var2.a = 0;
                    }
                }
            }
            i6 = i8;
        }
        return arrayListArr;
    }

    public static String d0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return wi6.M0(2131752730, null);
        }
        if (f0(arrayList)) {
            return wi6.M0(2131752729, null);
        }
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            x38 x38Var = (x38) arrayList.get(i);
            if (i > 0) {
                str = str.concat("\n");
            }
            str = str + x38.a(x38Var.a) + " - " + x38.a(x38Var.b);
        }
        return str;
    }

    public static boolean f0(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            x38 x38Var = (x38) arrayList.get(i2);
            if (i < x38Var.a) {
                return false;
            }
            i = x38Var.b;
        }
        return i == 1439 || i == 1440;
    }

    public static String k0(int i, TLRPC.User user, TL_account.TL_businessWorkHours tL_businessWorkHours) {
        if (tL_businessWorkHours == null) {
            return null;
        }
        ArrayList[] c0 = c0(tL_businessWorkHours.weekly_open);
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(wi6.a0(null, null, 2131752734, moc.r(user)));
            sb.append("\n");
        }
        for (int i2 = 0; i2 < 7; i2++) {
            ArrayList arrayList = c0[i2];
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, wi6.D0().y);
            sb.append(displayName.substring(0, 1).toUpperCase() + displayName.substring(1));
            sb.append(": ");
            if (f0(arrayList)) {
                sb.append(wi6.M0(2131752716, null));
            } else if (arrayList.isEmpty()) {
                sb.append(wi6.M0(2131752720, null));
            } else {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    x38 x38Var = (x38) arrayList.get(i3);
                    sb.append(x38.a(x38Var.a));
                    sb.append(" - ");
                    sb.append(x38.a(x38Var.b));
                }
            }
            sb.append("\n");
        }
        TLRPC.TL_timezone a = y5c.b(i).a(tL_businessWorkHours.timezone_id);
        if (((Calendar.getInstance().getTimeZone().getRawOffset() / 1000) - (a == null ? 0 : a.utc_offset)) / 60 != 0 && a != null) {
            y5c.b(i);
            sb.append(wi6.a0(null, null, 2131752735, y5c.e(a, true)));
        }
        return sb.toString();
    }

    public final void Z(int i) {
        if ((this.f[i].isEmpty() ? null : (x38) o40.h(1, this.f[i])) != null) {
            int i2 = (i + 6) % 7;
            x38 x38Var = this.f[i2].isEmpty() ? null : (x38) o40.h(1, this.f[i2]);
            if (x38Var == null || x38Var.b <= 1439) {
                return;
            }
            x38Var.b = 1439;
            if (x38Var.a >= 1439) {
                this.f[i2].remove(x38Var);
            }
            View J1 = this.a.J1(i2);
            if (J1 instanceof iy7) {
                ((iy7) J1).setValue(d0(this.f[i2]));
            } else {
                this.a.g3.O(true);
            }
        }
    }

    public final void a0(boolean z) {
        if (this.b == null) {
            return;
        }
        this.b.a(e0(), z);
    }

    public final void b0(ArrayList arrayList) {
        String M0 = wi6.M0(2131752739, null);
        String M02 = wi6.M0(2131752724, null);
        ykc ykcVar = new ykc(2);
        ykcVar.m = M0;
        ykcVar.p = M02;
        ykcVar.k = R.raw.biz_clock;
        arrayList.add(ykcVar);
        ykc i = ykc.i(-1, wi6.M0(2131752704, null));
        i.N(this.d);
        arrayList.add(i);
        arrayList.add(ykc.D(-100, null));
        if (!this.d) {
            return;
        }
        arrayList.add(ykc.v(wi6.M0(2131752739, null)));
        int i2 = 0;
        while (true) {
            ArrayList[] arrayListArr = this.f;
            if (i2 >= arrayListArr.length) {
                arrayList.add(ykc.D(-101, null));
                arrayList.add(ykc.f(wi6.M0(2131752703, null), y5c.b(this.currentAccount).d(this.n, false), -2));
                arrayList.add(ykc.D(-102, null));
                return;
            }
            if (arrayListArr[i2] == null) {
                arrayListArr[i2] = new ArrayList();
            }
            String displayName = DayOfWeek.values()[i2].getDisplayName(TextStyle.FULL, wi6.D0().y);
            String str = displayName.substring(0, 1).toUpperCase() + displayName.substring(1);
            String d0 = d0(this.f[i2]);
            ykc ykcVar2 = new ykc(5);
            ykcVar2.d = i2;
            ykcVar2.m = str;
            ykcVar2.n = d0;
            ykcVar2.N(!this.f[i2].isEmpty());
            arrayList.add(ykcVar2);
            i2++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131752739, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 15));
        this.b = this.simpleActionBar.C(1, wi6.M0(2131745536, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        pmc pmcVar = new pmc(this, new ny4((Object) this, (byte) 25), new rq6(this, (byte) 26), null);
        this.a = pmcVar;
        pmcVar.z1();
        pmc pmcVar2 = this.a;
        pmcVar2.g3.r = false;
        pmcVar2.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, o6f.c(-1.0f, -1));
        j0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jmc jmcVar;
        if (i == xw7.G0) {
            j0();
            return;
        }
        if (i == xw7.x3) {
            if (this.e == null) {
                this.n = y5c.b(this.currentAccount).c();
            }
            pmc pmcVar = this.a;
            if (pmcVar == null || (jmcVar = pmcVar.g3) == null) {
                return;
            }
            jmcVar.O(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e0() {
        if ((this.e != null) != this.d || !TextUtils.equals(this.h, this.n)) {
            return true;
        }
        if (this.e != null && this.d) {
            if (this.f == null) {
                return true;
            }
            int i = 0;
            loop0: while (true) {
                ArrayList[] arrayListArr = this.e;
                if (i >= arrayListArr.length) {
                    break;
                }
                if (arrayListArr[i].size() != this.f[i].size()) {
                    return true;
                }
                for (int i2 = 0; i2 < this.f[i].size(); i2++) {
                    x38 x38Var = (x38) this.e[i].get(i2);
                    x38 x38Var2 = (x38) this.f[i].get(i2);
                    if (x38Var.a != x38Var2.a || x38Var.b != x38Var2.b) {
                        break loop0;
                    }
                }
                i++;
            }
        }
        return false;
    }

    public final /* synthetic */ void g0(View view, String str) {
        y5c b = y5c.b(this.currentAccount);
        this.n = str;
        ((gxb) view).w(b.d(str, false), true);
        a0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            this.b.b(false);
            j41.e0(tL_error);
        } else {
            if (tLObject instanceof TLRPC.TL_boolFalse) {
                if (getParentActivity() != null) {
                    this.b.b(false);
                    m0c.x(null, 2131743356, j41.b0(this), null);
                    return;
                }
                return;
            }
            if (this.isFinished || this.finishing) {
                return;
            }
            finishFragment();
        }
    }

    public final void i0() {
        if (this.b.y.f) {
            return;
        }
        if (!e0()) {
            finishFragment();
            return;
        }
        this.b.b(true);
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        TLMethod_account_updateBusinessWorkHours tLMethod_account_updateBusinessWorkHours = new TLMethod_account_updateBusinessWorkHours();
        ArrayList[] arrayListArr = this.f;
        ArrayList arrayList = new ArrayList();
        if (arrayListArr != null) {
            for (int i = 0; i < arrayListArr.length; i++) {
                if (arrayListArr[i] != null) {
                    for (int i2 = 0; i2 < arrayListArr[i].size(); i2++) {
                        x38 x38Var = (x38) arrayListArr[i].get(i2);
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = new TL_account.TL_businessWeeklyOpen();
                        int i3 = i * 1440;
                        tL_businessWeeklyOpen.start_minute = x38Var.a + i3;
                        tL_businessWeeklyOpen.end_minute = i3 + x38Var.b;
                        arrayList.add(tL_businessWeeklyOpen);
                    }
                }
            }
        }
        if (this.d && !arrayList.isEmpty()) {
            TL_account.TL_businessWorkHours tL_businessWorkHours = new TL_account.TL_businessWorkHours();
            tL_businessWorkHours.timezone_id = this.n;
            tL_businessWorkHours.weekly_open.addAll(arrayList);
            tLMethod_account_updateBusinessWorkHours.business_work_hours = tL_businessWorkHours;
            if (a2 != null) {
                a2.flags2 |= 1;
                a2.business_work_hours = tL_businessWorkHours;
            }
        } else if (a2 != null) {
            a2.flags2 &= -2;
            a2.business_work_hours = null;
        }
        getConnectionsManager().sendRequest(tLMethod_account_updateBusinessWorkHours, new ef5(this, (byte) 15));
        getMessagesStorage().p2(a2, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        jmc jmcVar;
        if (this.c) {
            return;
        }
        TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
        if (a2 == null) {
            getMessagesController().q3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessWorkHours tL_businessWorkHours = a2.business_work_hours;
        boolean z = tL_businessWorkHours != null;
        this.d = z;
        if (!z) {
            String c = y5c.b(this.currentAccount).c();
            this.n = c;
            this.h = c;
            this.e = null;
            this.f = new ArrayList[7];
            int i = 0;
            while (true) {
                ArrayList[] arrayListArr = this.f;
                if (i >= arrayListArr.length) {
                    break;
                }
                arrayListArr[i] = new ArrayList();
                if (i >= 0 && i < 5) {
                    this.f[i].add(new x38(0, 1439));
                }
                i++;
            }
        } else {
            String str = tL_businessWorkHours.timezone_id;
            this.n = str;
            this.h = str;
            this.e = c0(tL_businessWorkHours.weekly_open);
            this.f = c0(a2.business_work_hours.weekly_open);
        }
        pmc pmcVar = this.a;
        if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
            jmcVar.O(true);
        }
        a0(false);
        this.c = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        y5c.b(this.currentAccount).g();
        this.n = y5c.b(this.currentAccount).c();
        getNotificationCenter().b(this, xw7.G0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.G0);
        super.onFragmentDestroy();
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
