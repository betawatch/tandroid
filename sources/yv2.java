// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class yv2 implements kkc, xw3, wf3, os2, Continuation, rd9, OnSuccessListener, m8, mua, pc6, ov2, of3, bn4, sd9, td, ch7, e6, aq8, vp3, by7, fxa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yv2(ik ikVar, ze6 ze6Var, xx6 xx6Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.b = xx6Var;
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // vp3
    public final void a(long j, long j2) {
        long[] jArr = (long[]) this.b;
        ExecutorService executorService = DictationLid.a;
        long[] jArr2 = (long[]) DictationAsr.i.get("tinylid.bin");
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - jArr[0] > 100) {
            jArr[0] = elapsedRealtime;
            DictationAsr.p();
        }
    }

    @Override // ov2
    public final void accept(Object obj) {
        ((tt3) obj).a((ll2) this.b);
    }

    @Override // ch7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((q40) this.b).run();
        return true;
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        yfc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                l33 l33Var = (l33) obj2;
                HashSet hashSet = l33Var.S1;
                if (!l33Var.T1 && (G = l33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof TLRPC.User) {
                        j = ((TLRPC.User) obj).id;
                    } else if (obj instanceof TLRPC.Chat) {
                        j = ((TLRPC.Chat) obj).id;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof haa) {
                        ((haa) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0227  */
    @Override // sd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, final View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.Chat chat;
        String str;
        uo2 uo2Var;
        boolean z;
        boolean z2;
        sy5 sy5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final mk3 mk3Var = (mk3) this.b;
        if (mk3Var.O == 0.0f && mk3Var.o0 == 0.0f) {
            final long j = ((si3) view).F;
            xl3 xl3Var = mk3Var.P0;
            i2 = ((e) xl3Var).currentAccount;
            byte b2 = 1;
            yw6.d0(i2).P0(true);
            sy5 K = sy5.K(xl3Var, view);
            K.G.set(0, ul.M(8.0f), 0, 0);
            K.Z(svb.c0(ul.M(12.0f), ul.M(12.0f), xl3Var.getThemedColor(svb.d6)));
            K.d0(0.0f, ul.M(8.0f));
            xl3Var.M0 = K;
            if (!ijc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) xl3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != uic.h(i3).e()) {
                    final TLRPC.User X1 = xl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = xl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = xv7.p(j, 0L, false);
                    i4 = ((e) xl3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) xl3Var).currentAccount;
                    boolean N3 = qh7.s1(i5).N3();
                    i6 = ((e) xl3Var).currentAccount;
                    boolean p2 = uic.h(i6).p();
                    i7 = ((e) xl3Var).currentAccount;
                    boolean K2 = qh7.s1(i7).O1().K(j);
                    i8 = ((e) xl3Var).currentAccount;
                    boolean G = qh7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = mk3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        uo2Var = null;
                    } else {
                        Drawable drawable2 = mk3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            qwb.x(mk3Var, drawable2, svb.F8, xl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(qo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        uo2Var = new uo2(drawable2, drawable);
                    }
                    if (j < 0 && xl3Var.u3().i(j)) {
                        final byte b5 = 4;
                        xl3Var.M0.a(R.drawable.msg_stories_add, null, fg6.M0(2131754377, null), null, svb.F8, svb.E8, new Runnable() { // from class: ik3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                mk3 mk3Var2 = mk3Var;
                                switch (b6) {
                                    case 0:
                                        mk3Var2.P0.presentFragment(gw1.ga(j2));
                                        break;
                                    case 1:
                                        ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        xl3 xl3Var2 = mk3Var2.P0;
                                        i10 = ((e) xl3Var2).currentAccount;
                                        yw6.d0(i10).R1(j2);
                                        xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        mk3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        mk3Var2.P0.presentFragment(gw1.ga(j2));
                                        break;
                                    default:
                                        mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) xl3Var).currentAccount;
                        if (yw6.d0(i9).I(j)) {
                            z = true;
                            sy5 sy5Var2 = xl3Var.M0;
                            final byte b6 = 5;
                            sy5Var2.l(R.drawable.msg_discussion, fg6.M0(2131745274, null), new Runnable() { // from class: ik3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b62) {
                                        case 0:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        case 1:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            yw6.d0(i10).R1(j2);
                                            xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            mk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        default:
                                            mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            sy5Var2.l(R.drawable.msg_openprofile, fg6.M0(2131747461, null), new Runnable() { // from class: ik3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b62) {
                                        case 0:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        case 1:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            yw6.d0(i10).R1(j2);
                                            xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            mk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        default:
                                            mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            sy5Var2.l(R.drawable.msg_channel, fg6.M0(!se2.V(chat) ? 2131747486 : 2131747474, null), new Runnable() { // from class: ik3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b62) {
                                        case 0:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        case 1:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            yw6.d0(i10).R1(j2);
                                            xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            mk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        default:
                                            mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            sy5Var2.l(R.drawable.msg_mute, fg6.M0(2131747538, null), new Runnable() { // from class: jk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b10) {
                                        case 0:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            qh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            xl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            h41.b0(xl3Var2).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, trim)), null, null).j();
                                            break;
                                        default:
                                            xl3 xl3Var3 = mk3Var2.P0;
                                            i11 = ((e) xl3Var3).currentAccount;
                                            qh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            xl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            h41.b0(xl3Var3).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            sy5Var2.H();
                            final byte b10 = 1;
                            sy5Var2.l(R.drawable.msg_unmute, fg6.M0(2131747535, null), new Runnable() { // from class: jk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b102) {
                                        case 0:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            qh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            xl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            h41.b0(xl3Var2).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, trim)), null, null).j();
                                            break;
                                        default:
                                            xl3 xl3Var3 = mk3Var2.P0;
                                            i11 = ((e) xl3Var3).currentAccount;
                                            qh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            xl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            h41.b0(xl3Var3).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            sy5Var2.H();
                            final byte b11 = 0;
                            sy5Var2.l(R.drawable.msg_stories_stealth2, fg6.M0(2131743156, null), new Runnable() { // from class: kk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nvb nvbVar;
                                    int i10;
                                    nvb nvbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    mk3 mk3Var2 = mk3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = qh7.s1(uic.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) xl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof si3) {
                                                        xl3Var2.F0.i((si3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = mk3Var2.getContext();
                                            nvbVar = ((e) xl3Var2).resourceProvider;
                                            v9b v9bVar = new v9b(context, 0.0f, 1, nvbVar);
                                            v9bVar.k1 = new lk3(mk3Var2, view2, b14);
                                            xl3Var2.showDialog(v9bVar);
                                            break;
                                        default:
                                            Context context2 = mk3Var2.getContext();
                                            xl3 xl3Var3 = mk3Var2.P0;
                                            nvbVar2 = ((e) xl3Var3).resourceProvider;
                                            v9b v9bVar2 = new v9b(context2, 0.0f, 1, nvbVar2);
                                            v9bVar2.k1 = new lk3(mk3Var2, view2, b13);
                                            xl3Var3.showDialog(v9bVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            sy5Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = fg6.M0(2131743156, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: kk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    nvb nvbVar;
                                    int i10;
                                    nvb nvbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    mk3 mk3Var2 = mk3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = qh7.s1(uic.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) xl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof si3) {
                                                        xl3Var2.F0.i((si3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = mk3Var2.getContext();
                                            nvbVar = ((e) xl3Var2).resourceProvider;
                                            v9b v9bVar = new v9b(context, 0.0f, 1, nvbVar);
                                            v9bVar.k1 = new lk3(mk3Var2, view2, b14);
                                            xl3Var2.showDialog(v9bVar);
                                            break;
                                        default:
                                            Context context2 = mk3Var2.getContext();
                                            xl3 xl3Var3 = mk3Var2.P0;
                                            nvbVar2 = ((e) xl3Var3).resourceProvider;
                                            v9b v9bVar2 = new v9b(context2, 0.0f, 1, nvbVar2);
                                            v9bVar2.k1 = new lk3(mk3Var2, view2, b13);
                                            xl3Var3.showDialog(v9bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                sy5Var = sy5Var2;
                            } else {
                                sy5Var2.a(R.drawable.msg_stories_stealth2, uo2Var, M02, null, svb.F8, svb.E8, runnable);
                                sy5Var = sy5Var2;
                            }
                            sy5Var.H();
                            boolean z3 = z && !xl3Var.F3();
                            String M03 = fg6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            sy5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: ik3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b62) {
                                        case 0:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        case 1:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            yw6.d0(i10).R1(j2);
                                            xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            mk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        default:
                                            mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            sy5Var.H();
                            final byte b13 = 2;
                            sy5Var.l(R.drawable.msg_unarchive, fg6.M0(2131743511, null), new Runnable() { // from class: ik3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b62) {
                                        case 0:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        case 1:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            yw6.d0(i10).R1(j2);
                                            xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            mk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        default:
                                            mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, z && xl3Var.F3());
                            sy5Var.H();
                            b = 3;
                            sy5Var.l(R.drawable.msg_delete, fg6.M0(2131744347, null), new Runnable() { // from class: ik3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    mk3 mk3Var2 = mk3Var;
                                    switch (b62) {
                                        case 0:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        case 1:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            xl3 xl3Var2 = mk3Var2.P0;
                                            i10 = ((e) xl3Var2).currentAccount;
                                            yw6.d0(i10).R1(j2);
                                            xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            mk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            mk3Var2.P0.presentFragment(gw1.ga(j2));
                                            break;
                                        default:
                                            mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    sy5 sy5Var22 = xl3Var.M0;
                    final byte b62 = 5;
                    sy5Var22.l(R.drawable.msg_discussion, fg6.M0(2131745274, null), new Runnable() { // from class: ik3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            mk3 mk3Var2 = mk3Var;
                            switch (b622) {
                                case 0:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                case 1:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    yw6.d0(i10).R1(j2);
                                    xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    mk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                default:
                                    mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    sy5Var22.l(R.drawable.msg_openprofile, fg6.M0(2131747461, null), new Runnable() { // from class: ik3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            mk3 mk3Var2 = mk3Var;
                            switch (b622) {
                                case 0:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                case 1:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    yw6.d0(i10).R1(j2);
                                    xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    mk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                default:
                                    mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    sy5Var22.l(R.drawable.msg_channel, fg6.M0(!se2.V(chat) ? 2131747486 : 2131747474, null), new Runnable() { // from class: ik3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            mk3 mk3Var2 = mk3Var;
                            switch (b622) {
                                case 0:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                case 1:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    yw6.d0(i10).R1(j2);
                                    xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    mk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                default:
                                    mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    sy5Var22.l(R.drawable.msg_mute, fg6.M0(2131747538, null), new Runnable() { // from class: jk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            mk3 mk3Var2 = mk3Var;
                            switch (b102) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    qh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    xl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    h41.b0(xl3Var2).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, trim)), null, null).j();
                                    break;
                                default:
                                    xl3 xl3Var3 = mk3Var2.P0;
                                    i11 = ((e) xl3Var3).currentAccount;
                                    qh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    xl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    h41.b0(xl3Var3).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    sy5Var22.H();
                    final byte b102 = 1;
                    sy5Var22.l(R.drawable.msg_unmute, fg6.M0(2131747535, null), new Runnable() { // from class: jk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            mk3 mk3Var2 = mk3Var;
                            switch (b1022) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    qh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    xl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    h41.b0(xl3Var2).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, trim)), null, null).j();
                                    break;
                                default:
                                    xl3 xl3Var3 = mk3Var2.P0;
                                    i11 = ((e) xl3Var3).currentAccount;
                                    qh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    xl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    h41.b0(xl3Var3).V(Arrays.asList(user), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    sy5Var22.H();
                    final byte b112 = 0;
                    sy5Var22.l(R.drawable.msg_stories_stealth2, fg6.M0(2131743156, null), new Runnable() { // from class: kk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            nvb nvbVar;
                            int i10;
                            nvb nvbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            mk3 mk3Var2 = mk3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = qh7.s1(uic.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) xl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof si3) {
                                                xl3Var2.F0.i((si3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = mk3Var2.getContext();
                                    nvbVar = ((e) xl3Var2).resourceProvider;
                                    v9b v9bVar = new v9b(context, 0.0f, 1, nvbVar);
                                    v9bVar.k1 = new lk3(mk3Var2, view2, b14);
                                    xl3Var2.showDialog(v9bVar);
                                    break;
                                default:
                                    Context context2 = mk3Var2.getContext();
                                    xl3 xl3Var3 = mk3Var2.P0;
                                    nvbVar2 = ((e) xl3Var3).resourceProvider;
                                    v9b v9bVar2 = new v9b(context2, 0.0f, 1, nvbVar2);
                                    v9bVar2.k1 = new lk3(mk3Var2, view2, b132);
                                    xl3Var3.showDialog(v9bVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    sy5Var22.H();
                    if (N3) {
                    }
                    String M022 = fg6.M0(2131743156, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: kk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            nvb nvbVar;
                            int i10;
                            nvb nvbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            mk3 mk3Var2 = mk3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = qh7.s1(uic.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) xl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof si3) {
                                                xl3Var2.F0.i((si3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = mk3Var2.getContext();
                                    nvbVar = ((e) xl3Var2).resourceProvider;
                                    v9b v9bVar = new v9b(context, 0.0f, 1, nvbVar);
                                    v9bVar.k1 = new lk3(mk3Var2, view2, b14);
                                    xl3Var2.showDialog(v9bVar);
                                    break;
                                default:
                                    Context context2 = mk3Var2.getContext();
                                    xl3 xl3Var3 = mk3Var2.P0;
                                    nvbVar2 = ((e) xl3Var3).resourceProvider;
                                    v9b v9bVar2 = new v9b(context2, 0.0f, 1, nvbVar2);
                                    v9bVar2.k1 = new lk3(mk3Var2, view2, b132);
                                    xl3Var3.showDialog(v9bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    sy5Var.H();
                    if (z) {
                    }
                    String M032 = fg6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    sy5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: ik3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            mk3 mk3Var2 = mk3Var;
                            switch (b622) {
                                case 0:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                case 1:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    yw6.d0(i10).R1(j2);
                                    xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    mk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                default:
                                    mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    sy5Var.H();
                    final byte b132 = 2;
                    sy5Var.l(R.drawable.msg_unarchive, fg6.M0(2131743511, null), new Runnable() { // from class: ik3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            mk3 mk3Var2 = mk3Var;
                            switch (b622) {
                                case 0:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                case 1:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    yw6.d0(i10).R1(j2);
                                    xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    mk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                default:
                                    mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, z && xl3Var.F3());
                    sy5Var.H();
                    b = 3;
                    sy5Var.l(R.drawable.msg_delete, fg6.M0(2131744347, null), new Runnable() { // from class: ik3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            mk3 mk3Var2 = mk3Var;
                            switch (b622) {
                                case 0:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                case 1:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ul.f3(new mj3(mk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    xl3 xl3Var2 = mk3Var2.P0;
                                    i10 = ((e) xl3Var2).currentAccount;
                                    yw6.d0(i10).R1(j2);
                                    xl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    mk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    mk3Var2.P0.presentFragment(gw1.ga(j2));
                                    break;
                                default:
                                    mk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (xl3Var.R3) {
                    sy5 sy5Var3 = xl3Var.M0;
                    String M04 = fg6.M0(2131754377, null);
                    int i10 = svb.F8;
                    int i11 = svb.E8;
                    sy5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new ki3(mk3Var, b2));
                    xl3Var.M0.a(R.drawable.msg_stories_archive, null, fg6.M0(2131754108, null), null, i10, i11, new ki3(mk3Var, b3));
                    xl3Var.M0.a(R.drawable.msg_stories_saved, null, fg6.M0(2131745558, null), null, i10, i11, new ki3(mk3Var, b4));
                    b = 3;
                } else {
                    mk3 mk3Var2 = xl3Var.F0;
                    if (mk3Var2 != null) {
                        mk3Var2.n();
                    }
                }
                sy5 sy5Var4 = xl3Var.M0;
                sy5Var4.i = b;
                sy5Var4.d0(ul.M(-8.0f), ul.M(-10.0f));
                sy5Var4.c0();
                return false;
            }
            by0.E.a();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // os2
    public final Object d0(vn2 vn2Var) {
        String str;
        String str2;
        f27 f27Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        rl4 rl4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        mia b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        ol4 ol4Var = (ol4) vn2Var.b(ol4.class);
        xl4 xl4Var = (xl4) vn2Var.b(xl4.class);
        n08 o = vn2Var.o(b13.class);
        n08 o2 = vn2Var.o(fk.class);
        n08 o3 = vn2Var.o(jm4.class);
        ExecutorService executorService = (ExecutorService) vn2Var.j(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) vn2Var.j(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) vn2Var.j(crashlyticsRegistrar.c);
        ol4Var.a();
        Context context = ol4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        f27 f27Var2 = new f27(executorService, executorService2);
        ng4 ng4Var = new ng4();
        String str4 = ((ga0) jv8.a.b(context)).a;
        ng4Var.a = str4;
        File filesDir = context.getFilesDir();
        ng4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? dp2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ng4.c(file);
        ng4Var.c = file;
        File file2 = new File(file, "open-sessions");
        ng4.c(file2);
        ng4Var.d = file2;
        File file3 = new File(file, "reports");
        ng4.c(file3);
        ng4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        ng4.c(file4);
        ng4Var.f = file4;
        File file5 = new File(file, "native-reports");
        ng4.c(file5);
        ng4Var.h = file5;
        t83 t83Var = new t83(ol4Var);
        iq5 iq5Var = new iq5(context, packageName, xl4Var, t83Var);
        b13 b13Var = new b13(o);
        hk hkVar = new hk(o2);
        v03 v03Var = new v03(t83Var, ng4Var);
        sm4 sm4Var = sm4.a;
        nha nhaVar = nha.a;
        sm4 sm4Var2 = sm4.a;
        qm4 a = sm4.a(nhaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + nhaVar + " already registered.");
        } else {
            a.b = v03Var;
            Log.d("FirebaseSessions", "Subscriber " + nhaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        fe1 fe1Var = new fe1(ol4Var, iq5Var, b13Var, t83Var, new gk(hkVar), new gk(hkVar), ng4Var, v03Var, new sg9((Object) o3, (byte) 0), f27Var2);
        f27 f27Var3 = (f27) fe1Var.n;
        ol4Var.a();
        String str6 = ol4Var.c.b;
        int e = dp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = dp2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = dp2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = dp2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = dp2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            f27Var = f27Var3;
            str3 = str6;
            i = 2;
            i2 = 1;
            i3 = 3;
            String format = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, format, null);
            }
        } else {
            i = 2;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i5 = 0;
                while (i5 < stringArray3.length) {
                    int i6 = i5;
                    arrayList.add(new h21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    f27Var3 = f27Var3;
                }
                f27Var = f27Var3;
                str3 = str6;
            } else {
                f27Var = f27Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = f10.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            h21 h21Var = (h21) obj;
            String str7 = h21Var.a;
            String str8 = h21Var.b;
            String str9 = h21Var.c;
            int i9 = size;
            StringBuilder l = pvb.l("Build id for ", str7, " on ", str8, ": ");
            l.append(str9);
            String sb2 = l.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        int i10 = i;
        String str10 = str3;
        try {
            vr a2 = vr.a(context, iq5Var, str10, string, arrayList, new fj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, i10)) {
                Log.v(str5, str11, null);
            }
            grf grfVar = new grf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = iq5Var.d();
            lcf lcfVar = new lcf((byte) 27);
            cp8 cp8Var = new cp8(lcfVar, (byte) 15);
            v35 v35Var = new v35(ng4Var);
            Locale locale = Locale.US;
            xe3 xe3Var = new xe3(xg4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), grfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = iq5.h;
            String p = xg4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = dp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = dp2.e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {e5 != 0 ? context.getResources().getString(e5) : null, str10, str13, str12};
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            while (i11 < 4) {
                String str16 = strArr[i11];
                String[] strArr2 = strArr;
                if (str16 != null) {
                    arrayList2.add(str16.replace("-", "").toLowerCase(Locale.US));
                }
                i11++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                sb3.append((String) obj2);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            md1 md1Var = new md1(context, new gja(str10, p, replaceAll, replaceAll2, iq5Var, sb4.length() > 0 ? dp2.k(sb4) : null, str13, str12, gu2.f(d != null ? 4 : i2)), lcfVar, cp8Var, v35Var, xe3Var, t83Var);
            AtomicReference atomicReference = (AtomicReference) md1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) md1Var.g;
            if (!((Context) md1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((gja) md1Var.c).f) || (b2 = md1Var.b(i2)) == null) {
                mia b3 = md1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                t83 t83Var2 = (t83) md1Var.f;
                Task task2 = t83Var2.h.getTask();
                synchronized (t83Var2.c) {
                    task = t83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = dw5.c(task2, task).onSuccessTask((j23) f27Var2.b, new xp4(md1Var, f27Var2, 0 == true ? 1 : 0, (byte) 25));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new ql4(b));
            ng4 ng4Var2 = (ng4) fe1Var.h;
            Context context2 = (Context) fe1Var.a;
            boolean c = dp2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", dp2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str17 = a2.b;
            if (c) {
                if (TextUtils.isEmpty(str17)) {
                    Log.e(str5, ".");
                    Log.e(str5, ".     |  | ");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".   \\ |  | /");
                    Log.e(str5, ".    \\    /");
                    Log.e(str5, ".     \\  /");
                    Log.e(str5, ".      \\/");
                    Log.e(str5, ".");
                    Log.e(str5, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    Log.e(str5, ".");
                    Log.e(str5, ".      /\\");
                    Log.e(str5, ".     /  \\");
                    Log.e(str5, ".    /    \\");
                    Log.e(str5, ".   / |  | \\");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".");
                    fpb.c("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new v61().a;
            try {
                byte b4 = 16;
                boolean z = false;
                fe1Var.e = new e27("crash_marker", ng4Var2, z, b4);
                fe1Var.d = new e27("initialization_marker", ng4Var2, z, b4);
                f27 f27Var4 = f27Var;
                ss2 ss2Var = new ss2(str18, ng4Var2, f27Var4);
                fj2 fj2Var = new fj2(ng4Var2);
                xp4 xp4Var = new xp4(new aya[]{new grf((byte) 24)});
                ((n08) ((sg9) fe1Var.m).b).a(new hb8((byte) 20));
                fe1Var.f = new z03((Context) fe1Var.a, (iq5) fe1Var.g, (t83) fe1Var.b, (ng4) fe1Var.h, (e27) fe1Var.e, a2, ss2Var, fj2Var, kha.d((Context) fe1Var.a, (iq5) fe1Var.g, (ng4) fe1Var.h, a2, fj2Var, ss2Var, xp4Var, md1Var, (xp4) fe1Var.c, (v03) fe1Var.k, (f27) fe1Var.n), (b13) fe1Var.l, (gk) fe1Var.j, (v03) fe1Var.k, (f27) fe1Var.n);
                e27 e27Var = (e27) fe1Var.d;
                boolean exists = new File((File) ((ng4) e27Var.c).c, (String) e27Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((j23) f27Var4.b).a.submit(new al(fe1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                z03 z03Var = (z03) fe1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((j23) z03Var.e.b).a(new dx2((Object) z03Var, (Object) str18, (byte) 4));
                i23 i23Var = new i23(new v35(z03Var, (byte) 19), md1Var, defaultUncaughtExceptionHandler, z03Var.j);
                z03Var.n = i23Var;
                Thread.setDefaultUncaughtExceptionHandler(i23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((z03) fe1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((j23) f27Var4.b).a(new a13(fe1Var, md1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    fe1Var.b(md1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                fe1Var.f = null;
            }
            rl4Var = new rl4(fe1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            rl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = er8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return rl4Var;
    }

    @Override // fxa
    public final void e(axa axaVar, float f, float f2) {
        ((jw3) this.b).i(axaVar, f, f2);
    }

    @Override // bn4
    public final void f(float f) {
        wmc wmcVar = ((rmc) this.b).b;
        if (wmcVar.f == f) {
            return;
        }
        wmcVar.f = f;
        wmcVar.c(false);
    }

    @Override // wf3
    public final void g(v39 v39Var) {
        b13 b13Var = (b13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        b13Var.b.set((b13) v39Var.get());
    }

    @Override // e6
    public final void h(Canvas canvas, float f, Rect rect, Paint paint) {
        ((ql3) this.b).S(canvas, f, rect, paint);
    }

    @Override // of3
    public final ig9 i(int i, l9c l9cVar, int[] iArr) {
        mf3 mf3Var = (mf3) this.b;
        vs5 p = ys5.p();
        for (int i2 = 0; i2 < l9cVar.a; i2++) {
            p.c(new jf3(i, l9cVar, i2, mf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // pc6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                ((jk) obj).u((j84) obj2);
                break;
            case 15:
                ((jk) obj).onSeekStarted((ik) obj2);
                break;
            case 16:
                ((jk) obj).j((tb3) obj2);
                break;
            default:
                ((jk) obj).a((xx6) obj2);
                break;
        }
    }

    @Override // mua
    public final void j(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((v30) this.b).e;
        rs3 rs3Var = (rs3) dataAutoDownloadActivity.c.get(i);
        if (rs3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (rs3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (rs3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            ss3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            ss3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            ss3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = qh7.s1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        ss3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            ce9 ce9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            ef9 L = ce9Var.L(i6 + i10);
            if (L != null) {
                v30 v30Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                v30Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        dw2 dw2Var = (dw2) this.b;
        View view = (View) obj2;
        int i = ((yfc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !dw2Var.Y;
                dw2Var.Y = z;
                ((osb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = dw2Var.getMessagesController().X1(Long.valueOf(dw2Var.I));
        if (X1 == null || dw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dw2Var.r, dw2Var.getParentActivity());
        String M0 = fg6.M0(2131751510, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.M0(2131754088, null);
        alertDialog$Builder.j(fg6.M0(2131751556, null), new j92((Object) dw2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((h9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // xw3
    public final void m() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // rd9
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                ((o33) obj2).invoke(obj);
                break;
            case 7:
                ((o43) obj2).invoke(obj);
                break;
            case 8:
                ((o43) obj2).invoke(obj);
                break;
            case 9:
                ((o43) obj2).invoke(obj);
                break;
            default:
                ((f53) obj2).invoke(obj);
                break;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        ((pg2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((x03) this.b).call();
    }

    @Override // by7
    public final zad w0(View view, zad zadVar) {
        kt3 kt3Var = (kt3) this.b;
        kt3Var.e = zadVar;
        uu5 I0 = ul.I0(zadVar, false);
        uu5 I02 = ul.I0(zadVar, true);
        if (!kt3Var.f.equals(I0) || !kt3Var.h.equals(I02)) {
            ul.m = I0.b;
            ul.n = I0.d;
            kt3Var.f = I0;
            kt3Var.h = I02;
            kt3Var.requestLayout();
        }
        int childCount = kt3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kt3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                gpc.b(childAt, zadVar);
            }
        }
        kt3Var.invalidate();
        return zad.b;
    }

    public /* synthetic */ yv2(ik ikVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ yv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mua
    public final void n() {
    }

    private final void o(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
