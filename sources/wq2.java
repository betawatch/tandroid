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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class wq2 implements o7, iyc, k14, fk3, mv2, Continuation, jo9, OnSuccessListener, m8, k6b, hl6, ny2, y0d, ts4, ko9, we, bq7, e6, f09, iu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wq2(pl plVar, rn6 rn6Var, w67 w67Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = w67Var;
    }

    @Override // jo9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // iu3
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
            DictationAsr.v();
        }
    }

    @Override // ny2
    public final void accept(Object obj) {
        ((iy3) obj).a((o7g) this.b);
    }

    @Override // bq7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((g60) this.b).run();
        return true;
    }

    @Override // y0d
    public final void c(v0d v0dVar) {
        fx7 fx7Var = (fx7) ((oo4) this.b).b;
        fx7Var.e.execute(new ar7(fx7Var, v0dVar, (byte) 15));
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
    @Override // ko9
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
        sr2 sr2Var;
        boolean z;
        boolean z2;
        g76 g76Var;
        final byte b;
        int i9;
        Drawable drawable;
        final vo3 vo3Var = (vo3) this.b;
        if (vo3Var.R == 0.0f && vo3Var.r0 == 0.0f) {
            final long j = ((dn3) view).I;
            gq3 gq3Var = vo3Var.S0;
            i2 = ((e) gq3Var).currentAccount;
            byte b2 = 1;
            x57.e0(i2).Q0(true);
            g76 K = g76.K(gq3Var, view);
            K.G.set(0, cn.M(8.0f), 0, 0);
            K.Z(l8c.a0(cn.M(12.0f), cn.M(12.0f), gq3Var.getThemedColor(l8c.X5)));
            K.d0(0.0f, cn.M(8.0f));
            gq3Var.P0 = K;
            if (!uwc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) gq3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != hwc.h(i3).e()) {
                    final TLRPC.User a2 = gq3Var.getMessagesController().a2(Long.valueOf(j));
                    TLRPC.Chat N0 = gq3Var.getMessagesController().N0(Long.valueOf(-j));
                    String p = h58.p(j, 0L, false);
                    i4 = ((e) gq3Var).currentAccount;
                    boolean k0 = NotificationsCustomSettingsActivity.k0(i4, j);
                    i5 = ((e) gq3Var).currentAccount;
                    boolean R3 = pq7.v1(i5).R3();
                    i6 = ((e) gq3Var).currentAccount;
                    boolean p2 = hwc.h(i6).p();
                    i7 = ((e) gq3Var).currentAccount;
                    boolean K2 = pq7.v1(i7).R1().K(j);
                    i8 = ((e) gq3Var).currentAccount;
                    boolean G = pq7.v1(i8).R1().G(j);
                    if (R3 || j <= 0 || p2 || (drawable = vo3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = N0;
                        str = p;
                        sr2Var = null;
                    } else {
                        Drawable drawable2 = vo3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = N0;
                            n9c.x(vo3Var, drawable2, l8c.z8, gq3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = N0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(or2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        sr2Var = new sr2(drawable2, drawable);
                    }
                    if (j < 0 && gq3Var.C3().i(j)) {
                        final byte b5 = 4;
                        gq3Var.P0.a(R.drawable.msg_stories_add, null, xo6.M0(2131754377, null), null, l8c.z8, l8c.y8, new Runnable() { // from class: ro3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                vo3 vo3Var2 = vo3Var;
                                switch (b6) {
                                    case 0:
                                        vo3Var2.S0.presentFragment(yx1.na(j2));
                                        break;
                                    case 1:
                                        cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        gq3 gq3Var2 = vo3Var2.S0;
                                        i10 = ((e) gq3Var2).currentAccount;
                                        x57.e0(i10).S1(j2);
                                        gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        vo3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        vo3Var2.S0.presentFragment(yx1.na(j2));
                                        break;
                                    default:
                                        vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (a2 != null && !a2.contact) {
                        i9 = ((e) gq3Var).currentAccount;
                        if (x57.e0(i9).J(j)) {
                            z = true;
                            g76 g76Var2 = gq3Var.P0;
                            final byte b6 = 5;
                            g76Var2.l(R.drawable.msg_discussion, xo6.M0(2131745154, null), new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b62) {
                                        case 0:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        case 1:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            x57.e0(i10).S1(j2);
                                            gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            vo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        default:
                                            vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            g76Var2.l(R.drawable.msg_openprofile, xo6.M0(2131747348, null), new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b62) {
                                        case 0:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        case 1:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            x57.e0(i10).S1(j2);
                                            gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            vo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        default:
                                            vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            g76Var2.l(R.drawable.msg_channel, xo6.M0(!hh2.V(chat) ? 2131747373 : 2131747361, null), new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b62) {
                                        case 0:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        case 1:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            x57.e0(i10).S1(j2);
                                            gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            vo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        default:
                                            vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            g76Var2.l(R.drawable.msg_mute, xo6.M0(2131747425, null), new Runnable() { // from class: so3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = a2;
                                    String str3 = str2;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b10) {
                                        case 0:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            pq7.v1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            gq3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d61.b0(gq3Var2).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                        default:
                                            gq3 gq3Var3 = vo3Var2.S0;
                                            i11 = ((e) gq3Var3).currentAccount;
                                            pq7.v1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            gq3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d61.b0(gq3Var3).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !k0 && j > 0);
                            g76Var2.H();
                            final byte b10 = 1;
                            g76Var2.l(R.drawable.msg_unmute, xo6.M0(2131747422, null), new Runnable() { // from class: so3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = a2;
                                    String str3 = str2;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b102) {
                                        case 0:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            pq7.v1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            gq3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d61.b0(gq3Var2).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                        default:
                                            gq3 gq3Var3 = vo3Var2.S0;
                                            i11 = ((e) gq3Var3).currentAccount;
                                            pq7.v1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            gq3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d61.b0(gq3Var3).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, k0 && j > 0);
                            g76Var2.H();
                            final byte b11 = 0;
                            g76Var2.l(R.drawable.msg_stories_stealth2, xo6.M0(2131743005, null), new Runnable() { // from class: to3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    h8c h8cVar;
                                    int i10;
                                    h8c h8cVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    vo3 vo3Var2 = vo3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pq7.v1(hwc.w0).R1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) gq3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof dn3) {
                                                        gq3Var2.I0.i((dn3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = vo3Var2.getContext();
                                            h8cVar = ((e) gq3Var2).resourceProvider;
                                            vlb vlbVar = new vlb(context, 0.0f, 1, h8cVar);
                                            vlbVar.n1 = new uo3(vo3Var2, view2, b14);
                                            gq3Var2.showDialog(vlbVar);
                                            break;
                                        default:
                                            Context context2 = vo3Var2.getContext();
                                            gq3 gq3Var3 = vo3Var2.S0;
                                            h8cVar2 = ((e) gq3Var3).resourceProvider;
                                            vlb vlbVar2 = new vlb(context2, 0.0f, 1, h8cVar2);
                                            vlbVar2.n1 = new uo3(vo3Var2, view2, b13);
                                            gq3Var3.showDialog(vlbVar2);
                                            break;
                                    }
                                }
                            }, R3 && j > 0 && p2 && K2 && !G);
                            g76Var2.H();
                            z2 = R3 && j > 0 && !p2 && K2 && !G;
                            String M0 = xo6.M0(2131743005, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: to3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    h8c h8cVar;
                                    int i10;
                                    h8c h8cVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    vo3 vo3Var2 = vo3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pq7.v1(hwc.w0).R1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) gq3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof dn3) {
                                                        gq3Var2.I0.i((dn3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = vo3Var2.getContext();
                                            h8cVar = ((e) gq3Var2).resourceProvider;
                                            vlb vlbVar = new vlb(context, 0.0f, 1, h8cVar);
                                            vlbVar.n1 = new uo3(vo3Var2, view2, b14);
                                            gq3Var2.showDialog(vlbVar);
                                            break;
                                        default:
                                            Context context2 = vo3Var2.getContext();
                                            gq3 gq3Var3 = vo3Var2.S0;
                                            h8cVar2 = ((e) gq3Var3).resourceProvider;
                                            vlb vlbVar2 = new vlb(context2, 0.0f, 1, h8cVar2);
                                            vlbVar2.n1 = new uo3(vo3Var2, view2, b13);
                                            gq3Var3.showDialog(vlbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                g76Var = g76Var2;
                            } else {
                                g76Var2.a(R.drawable.msg_stories_stealth2, sr2Var, M0, null, l8c.z8, l8c.y8, runnable);
                                g76Var = g76Var2;
                            }
                            g76Var.H();
                            boolean z3 = z && !gq3Var.N3();
                            String M02 = xo6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            g76Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b62) {
                                        case 0:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        case 1:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            x57.e0(i10).S1(j2);
                                            gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            vo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        default:
                                            vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            g76Var.H();
                            final byte b13 = 2;
                            g76Var.l(R.drawable.msg_unarchive, xo6.M0(2131743360, null), new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b62) {
                                        case 0:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        case 1:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            x57.e0(i10).S1(j2);
                                            gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            vo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        default:
                                            vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && gq3Var.N3());
                            g76Var.H();
                            b = 3;
                            g76Var.l(R.drawable.msg_delete, xo6.M0(2131744198, null), new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    vo3 vo3Var2 = vo3Var;
                                    switch (b62) {
                                        case 0:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        case 1:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gq3 gq3Var2 = vo3Var2.S0;
                                            i10 = ((e) gq3Var2).currentAccount;
                                            x57.e0(i10).S1(j2);
                                            gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            vo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            vo3Var2.S0.presentFragment(yx1.na(j2));
                                            break;
                                        default:
                                            vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    g76 g76Var22 = gq3Var.P0;
                    final byte b62 = 5;
                    g76Var22.l(R.drawable.msg_discussion, xo6.M0(2131745154, null), new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            vo3 vo3Var2 = vo3Var;
                            switch (b622) {
                                case 0:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                case 1:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    x57.e0(i10).S1(j2);
                                    gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                    break;
                                case 4:
                                    vo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                default:
                                    vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    g76Var22.l(R.drawable.msg_openprofile, xo6.M0(2131747348, null), new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            vo3 vo3Var2 = vo3Var;
                            switch (b622) {
                                case 0:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                case 1:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    x57.e0(i10).S1(j2);
                                    gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                    break;
                                case 4:
                                    vo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                default:
                                    vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    g76Var22.l(R.drawable.msg_channel, xo6.M0(!hh2.V(chat) ? 2131747373 : 2131747361, null), new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            vo3 vo3Var2 = vo3Var;
                            switch (b622) {
                                case 0:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                case 1:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    x57.e0(i10).S1(j2);
                                    gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                    break;
                                case 4:
                                    vo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                default:
                                    vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    g76Var22.l(R.drawable.msg_mute, xo6.M0(2131747425, null), new Runnable() { // from class: so3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = a2;
                            String str3 = str22;
                            vo3 vo3Var2 = vo3Var;
                            switch (b102) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    pq7.v1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    gq3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d61.b0(gq3Var2).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                                default:
                                    gq3 gq3Var3 = vo3Var2.S0;
                                    i11 = ((e) gq3Var3).currentAccount;
                                    pq7.v1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    gq3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d61.b0(gq3Var3).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !k0 && j > 0);
                    g76Var22.H();
                    final byte b102 = 1;
                    g76Var22.l(R.drawable.msg_unmute, xo6.M0(2131747422, null), new Runnable() { // from class: so3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = a2;
                            String str3 = str22;
                            vo3 vo3Var2 = vo3Var;
                            switch (b1022) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    pq7.v1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    gq3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d61.b0(gq3Var2).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryMutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                                default:
                                    gq3 gq3Var3 = vo3Var2.S0;
                                    i11 = ((e) gq3Var3).currentAccount;
                                    pq7.v1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    gq3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d61.b0(gq3Var3).V(Arrays.asList(user), cn.W2(xo6.a0("NotificationsStoryUnmutedHint", null, 2131747421, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, k0 && j > 0);
                    g76Var22.H();
                    final byte b112 = 0;
                    g76Var22.l(R.drawable.msg_stories_stealth2, xo6.M0(2131743005, null), new Runnable() { // from class: to3
                        @Override // java.lang.Runnable
                        public final void run() {
                            h8c h8cVar;
                            int i10;
                            h8c h8cVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            vo3 vo3Var2 = vo3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pq7.v1(hwc.w0).R1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) gq3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof dn3) {
                                                gq3Var2.I0.i((dn3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = vo3Var2.getContext();
                                    h8cVar = ((e) gq3Var2).resourceProvider;
                                    vlb vlbVar = new vlb(context, 0.0f, 1, h8cVar);
                                    vlbVar.n1 = new uo3(vo3Var2, view2, b14);
                                    gq3Var2.showDialog(vlbVar);
                                    break;
                                default:
                                    Context context2 = vo3Var2.getContext();
                                    gq3 gq3Var3 = vo3Var2.S0;
                                    h8cVar2 = ((e) gq3Var3).resourceProvider;
                                    vlb vlbVar2 = new vlb(context2, 0.0f, 1, h8cVar2);
                                    vlbVar2.n1 = new uo3(vo3Var2, view2, b132);
                                    gq3Var3.showDialog(vlbVar2);
                                    break;
                            }
                        }
                    }, R3 && j > 0 && p2 && K2 && !G);
                    g76Var22.H();
                    if (R3) {
                    }
                    String M03 = xo6.M0(2131743005, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: to3
                        @Override // java.lang.Runnable
                        public final void run() {
                            h8c h8cVar;
                            int i10;
                            h8c h8cVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            vo3 vo3Var2 = vo3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pq7.v1(hwc.w0).R1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) gq3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof dn3) {
                                                gq3Var2.I0.i((dn3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = vo3Var2.getContext();
                                    h8cVar = ((e) gq3Var2).resourceProvider;
                                    vlb vlbVar = new vlb(context, 0.0f, 1, h8cVar);
                                    vlbVar.n1 = new uo3(vo3Var2, view2, b14);
                                    gq3Var2.showDialog(vlbVar);
                                    break;
                                default:
                                    Context context2 = vo3Var2.getContext();
                                    gq3 gq3Var3 = vo3Var2.S0;
                                    h8cVar2 = ((e) gq3Var3).resourceProvider;
                                    vlb vlbVar2 = new vlb(context2, 0.0f, 1, h8cVar2);
                                    vlbVar2.n1 = new uo3(vo3Var2, view2, b132);
                                    gq3Var3.showDialog(vlbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    g76Var.H();
                    if (z) {
                    }
                    String M022 = xo6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    g76Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            vo3 vo3Var2 = vo3Var;
                            switch (b622) {
                                case 0:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                case 1:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    x57.e0(i10).S1(j2);
                                    gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                    break;
                                case 4:
                                    vo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                default:
                                    vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    g76Var.H();
                    final byte b132 = 2;
                    g76Var.l(R.drawable.msg_unarchive, xo6.M0(2131743360, null), new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            vo3 vo3Var2 = vo3Var;
                            switch (b622) {
                                case 0:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                case 1:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    x57.e0(i10).S1(j2);
                                    gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                    break;
                                case 4:
                                    vo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                default:
                                    vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && gq3Var.N3());
                    g76Var.H();
                    b = 3;
                    g76Var.l(R.drawable.msg_delete, xo6.M0(2131744198, null), new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            vo3 vo3Var2 = vo3Var;
                            switch (b622) {
                                case 0:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                case 1:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new wn3(vo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gq3 gq3Var2 = vo3Var2.S0;
                                    i10 = ((e) gq3Var2).currentAccount;
                                    x57.e0(i10).S1(j2);
                                    gq3Var2.getMessagesController().R1().l0(j2, true, false);
                                    break;
                                case 4:
                                    vo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    vo3Var2.S0.presentFragment(yx1.na(j2));
                                    break;
                                default:
                                    vo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (gq3Var.U3) {
                    g76 g76Var3 = gq3Var.P0;
                    String M04 = xo6.M0(2131754377, null);
                    int i10 = l8c.z8;
                    int i11 = l8c.y8;
                    g76Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new um3(vo3Var, b2));
                    gq3Var.P0.a(R.drawable.msg_stories_archive, null, xo6.M0(2131754076, null), null, i10, i11, new um3(vo3Var, b3));
                    gq3Var.P0.a(R.drawable.msg_stories_saved, null, xo6.M0(2131745444, null), null, i10, i11, new um3(vo3Var, b4));
                    b = 3;
                } else {
                    vo3 vo3Var2 = gq3Var.I0;
                    if (vo3Var2 != null) {
                        vo3Var2.n();
                    }
                }
                g76 g76Var4 = gq3Var.P0;
                g76Var4.i = b;
                g76Var4.d0(cn.M(-8.0f), cn.M(-10.0f));
                g76Var4.c0();
                return false;
            }
            tz0.H.a();
        }
        return false;
    }

    @Override // k14
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        htc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                j63 j63Var = (j63) obj2;
                HashSet hashSet = j63Var.V1;
                if (!j63Var.W1 && (G = j63Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof rla) {
                        ((rla) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
                break;
        }
    }

    @Override // o7
    public final void h(int i) {
        ar2 ar2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            ar2Var.a(i == 2);
        } else if (i == 3) {
            ar2Var.b();
        }
    }

    @Override // ts4
    public final void i(float f) {
        k1d k1dVar = ((f1d) this.b).b;
        if (k1dVar.f == f) {
            return;
        }
        k1dVar.f = f;
        k1dVar.c(false);
    }

    @Override // hl6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((ql) obj).o((jd4) obj2);
                break;
            case 17:
                ((ql) obj).onSeekStarted((pl) obj2);
                break;
            case 18:
                ((ql) obj).i((ye3) obj2);
                break;
            default:
                ((ql) obj).a((w67) obj2);
                break;
        }
    }

    @Override // k6b
    public final void j(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((ta2) this.b).e;
        hx3 hx3Var = (hx3) dataAutoDownloadActivity.c.get(i);
        if (hx3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (hx3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (hx3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            ix3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            ix3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            ix3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = pq7.v1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        ix3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            uo9 uo9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            vp9 N = uo9Var.N(i6 + i10);
            if (N != null) {
                ta2 ta2Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                ta2Var.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override // fk3
    public final void k(ne9 ne9Var) {
        y33 y33Var = (y33) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        y33Var.b.set((y33) ne9Var.get());
    }

    @Override // e6
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((zp3) this.b).S(canvas, f, rect, paint);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bz2 bz2Var = (bz2) this.b;
        View view = (View) obj2;
        int i = ((htc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !bz2Var.b0;
                bz2Var.b0 = z;
                ((g5c) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User a2 = bz2Var.getMessagesController().a2(Long.valueOf(bz2Var.L));
        if (a2 == null || bz2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bz2Var.r, bz2Var.getParentActivity());
        String M0 = xo6.M0(2131751475, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131754056, null);
        alertDialog$Builder.j(xo6.M0(2131751521, null), new lb2((Object) bz2Var, (Object) a2, (byte) 10));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((m63) obj2).invoke(obj);
                break;
            case 9:
                ((o73) obj2).invoke(obj);
                break;
            case 10:
                ((o73) obj2).invoke(obj);
                break;
            case 11:
                ((o73) obj2).invoke(obj);
                break;
            default:
                ((e83) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((t33) this.b).call();
    }

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        String str;
        String str2;
        bb7 bb7Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        kr4 kr4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        eua b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        hr4 hr4Var = (hr4) rq2Var.a(hr4.class);
        qr4 qr4Var = (qr4) rq2Var.a(qr4.class);
        qa8 l = rq2Var.l(y33.class);
        qa8 l2 = rq2Var.l(ml.class);
        qa8 l3 = rq2Var.l(cs4.class);
        ExecutorService executorService = (ExecutorService) rq2Var.g(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) rq2Var.g(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) rq2Var.g(crashlyticsRegistrar.c);
        hr4Var.a();
        Context context = hr4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        bb7 bb7Var2 = new bb7(executorService, executorService2);
        am4 am4Var = new am4();
        String str4 = ((xb0) s59.a.b(context)).a;
        am4Var.a = str4;
        File filesDir = context.getFilesDir();
        am4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? bs2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        am4.c(file);
        am4Var.c = file;
        File file2 = new File(file, "open-sessions");
        am4.c(file2);
        am4Var.d = file2;
        File file3 = new File(file, "reports");
        am4.c(file3);
        am4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        am4.c(file4);
        am4Var.f = file4;
        File file5 = new File(file, "native-reports");
        am4.c(file5);
        am4Var.h = file5;
        ub3 ub3Var = new ub3(hr4Var);
        ky5 ky5Var = new ky5(context, packageName, qr4Var, ub3Var);
        y33 y33Var = new y33(l);
        ol olVar = new ol(l2);
        r33 r33Var = new r33(ub3Var, am4Var);
        ks4 ks4Var = ks4.a;
        eta etaVar = eta.a;
        ks4 ks4Var2 = ks4.a;
        is4 a = ks4.a(etaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + etaVar + " already registered.");
        } else {
            a.b = r33Var;
            Log.d("FirebaseSessions", "Subscriber " + etaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        eg1 eg1Var = new eg1(hr4Var, ky5Var, y33Var, ub3Var, new nl(olVar), new nl(olVar), am4Var, r33Var, new zp8(l3, (byte) 11), bb7Var2);
        bb7 bb7Var3 = (bb7) eg1Var.n;
        hr4Var.a();
        String str6 = hr4Var.c.b;
        int e = bs2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = bs2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = bs2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = bs2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = bs2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            bb7Var = bb7Var3;
            str3 = str6;
            i = 0;
            i2 = 1;
            i3 = 3;
            String format = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, format, null);
            }
        } else {
            i = 0;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i5 = 0;
                while (i5 < stringArray3.length) {
                    int i6 = i5;
                    arrayList.add(new e41(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    bb7Var3 = bb7Var3;
                }
                bb7Var = bb7Var3;
                str3 = str6;
            } else {
                bb7Var = bb7Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = y50.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            e41 e41Var = (e41) obj;
            String str7 = e41Var.a;
            String str8 = e41Var.b;
            String str9 = e41Var.c;
            int i9 = size;
            StringBuilder l4 = xyb.l("Build id for ", str7, " on ", str8, ": ");
            l4.append(str9);
            String sb2 = l4.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            et a2 = et.a(context, ky5Var, str10, string, arrayList, new ab7(context, (byte) 24));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            cyf cyfVar = new cyf((byte) 21);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = ky5Var.d();
            sye syeVar = new sye();
            dw8 dw8Var = new dw8(syeVar, (byte) 17);
            ew6 ew6Var = new ew6(am4Var);
            Locale locale = Locale.US;
            oi3 oi3Var = new oi3(yz6.m("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), cyfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = ky5.h;
            String r = rl4.r(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = bs2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = bs2.e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {e5 != 0 ? context.getResources().getString(e5) : null, str10, str13, str12};
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            while (i10 < 4) {
                String str16 = strArr[i10];
                String[] strArr2 = strArr;
                if (str16 != null) {
                    arrayList2.add(str16.replace("-", "").toLowerCase(Locale.US));
                }
                i10++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                sb3.append((String) obj2);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            lf1 lf1Var = new lf1(context, new zua(str10, r, replaceAll, replaceAll2, ky5Var, sb4.length() > 0 ? bs2.k(sb4) : null, str13, str12, ax2.h(d != null ? 4 : i2)), syeVar, dw8Var, ew6Var, oi3Var, ub3Var);
            AtomicReference atomicReference = (AtomicReference) lf1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) lf1Var.g;
            if (!((Context) lf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((zua) lf1Var.c).f) || (b = lf1Var.b(i2)) == null) {
                eua b2 = lf1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                ub3 ub3Var2 = (ub3) lf1Var.f;
                Task task2 = ub3Var2.h.getTask();
                synchronized (ub3Var2.c) {
                    task = ub3Var2.d.getTask();
                }
                onSuccessTask = q46.c(task2, task).onSuccessTask((g53) bb7Var2.b, new aj4(lf1Var, bb7Var2, false, (byte) 29));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new jr4((byte) 4));
            am4 am4Var2 = (am4) eg1Var.h;
            Context context2 = (Context) eg1Var.a;
            boolean c = bs2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", bs2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    w5c.h("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new u81().a;
            try {
                byte b3 = 17;
                eg1Var.e = new ab7("crash_marker", am4Var2, b3);
                eg1Var.d = new ab7("initialization_marker", am4Var2, b3);
                bb7 bb7Var4 = bb7Var;
                am4 am4Var3 = new am4(str18, am4Var2, bb7Var4);
                bm2 bm2Var = new bm2(am4Var2);
                byte b4 = 25;
                ct4 ct4Var = new ct4(new x9b[]{new cyf(b4)});
                ((qa8) ((zp8) eg1Var.m).b).a(new qf8((byte) 26));
                eg1Var.f = new v33((Context) eg1Var.a, (ky5) eg1Var.g, (ub3) eg1Var.b, (am4) eg1Var.h, (ab7) eg1Var.e, a2, am4Var3, bm2Var, bta.d((Context) eg1Var.a, (ky5) eg1Var.g, (am4) eg1Var.h, a2, bm2Var, am4Var3, ct4Var, lf1Var, (aj4) eg1Var.c, (r33) eg1Var.k, (bb7) eg1Var.n), (y33) eg1Var.l, (nl) eg1Var.j, (r33) eg1Var.k, (bb7) eg1Var.n);
                ab7 ab7Var = (ab7) eg1Var.d;
                boolean exists = new File((File) ((am4) ab7Var.c).c, (String) ab7Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((g53) bb7Var4.b).a.submit(new hm(eg1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                v33 v33Var = (v33) eg1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((g53) v33Var.e.b).a(new a03((Object) v33Var, (Object) str18, (byte) 5));
                f53 f53Var = new f53(new n4a(v33Var, b4), lf1Var, defaultUncaughtExceptionHandler, v33Var.j);
                v33Var.n = f53Var;
                Thread.setDefaultUncaughtExceptionHandler(f53Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((v33) eg1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((g53) bb7Var4.b).a(new w33(eg1Var, lf1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    eg1Var.b(lf1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                eg1Var.f = null;
            }
            kr4Var = new kr4(eg1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            kr4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = j19.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return kr4Var;
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ((ij2) this.b).run();
    }

    public /* synthetic */ wq2(pl plVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ wq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // k6b
    public final void o() {
    }

    private final void g(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
