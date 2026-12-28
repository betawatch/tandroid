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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zn2 implements m7, b8f, ey3, bh3, ps2, Continuation, ze9, OnSuccessListener, k8, bva, we6, nv2, oaf, po4, af9, re, ti7, d6, rr8, br3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zn2(al alVar, eh6 eh6Var, rz6 rz6Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = rz6Var;
    }

    @Override // br3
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

    @Override // nv2
    public final void accept(Object obj) {
        ((bv3) obj).a((gn7) this.b);
    }

    @Override // ti7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((p50) this.b).run();
        return true;
    }

    @Override // oaf
    public final void d(laf lafVar) {
        xp7 xp7Var = (xp7) ((bf3) this.b).b;
        xp7Var.e.execute(new yj7(xp7Var, lafVar, (byte) 14));
    }

    @Override // ze9
    public final void e(float f, float f2, int i, View view) {
        d3f G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                e33 e33Var = (e33) obj2;
                HashSet hashSet = e33Var.V1;
                if (!e33Var.W1 && (G = e33Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof qzc) {
                        j = ((qzc) obj).id;
                    } else if (obj instanceof tub) {
                        j = ((tub) obj).id;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof hba) {
                        ((hba) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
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
    @Override // af9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(int i, final View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        tub tubVar;
        String str;
        vo2 vo2Var;
        boolean z;
        boolean z2;
        g16 g16Var;
        final byte b;
        int i9;
        Drawable drawable;
        final ql3 ql3Var = (ql3) this.b;
        if (ql3Var.R == 0.0f && ql3Var.r0 == 0.0f) {
            final long j = ((yj3) view).I;
            zm3 zm3Var = ql3Var.S0;
            i2 = ((e) zm3Var).currentAccount;
            byte b2 = 1;
            sy6.e0(i2).Q0(true);
            g16 K = g16.K(zm3Var, view);
            K.G.set(0, nm.M(8.0f), 0, 0);
            K.Z(aje.a0(nm.M(12.0f), nm.M(12.0f), zm3Var.getThemedColor(aje.X5)));
            K.d0(0.0f, nm.M(8.0f));
            zm3Var.P0 = K;
            if (!n6f.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) zm3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != b6f.h(i3).e()) {
                    final qzc b22 = zm3Var.getMessagesController().b2(Long.valueOf(j));
                    tub O0 = zm3Var.getMessagesController().O0(Long.valueOf(-j));
                    String p = xx7.p(j, 0L, false);
                    i4 = ((e) zm3Var).currentAccount;
                    boolean l0 = NotificationsCustomSettingsActivity.l0(i4, j);
                    i5 = ((e) zm3Var).currentAccount;
                    boolean T3 = gj7.w1(i5).T3();
                    i6 = ((e) zm3Var).currentAccount;
                    boolean p2 = b6f.h(i6).p();
                    i7 = ((e) zm3Var).currentAccount;
                    boolean K2 = gj7.w1(i7).S1().K(j);
                    i8 = ((e) zm3Var).currentAccount;
                    boolean G = gj7.w1(i8).S1().G(j);
                    if (T3 || j <= 0 || p2 || (drawable = ql3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        tubVar = O0;
                        str = p;
                        vo2Var = null;
                    } else {
                        Drawable drawable2 = ql3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            tubVar = O0;
                            cke.x(ql3Var, drawable2, aje.z8, zm3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            tubVar = O0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(ro2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        vo2Var = new vo2(drawable2, drawable);
                    }
                    if (j < 0 && zm3Var.C3().i(j)) {
                        final byte b5 = 4;
                        zm3Var.P0.a(R.drawable.msg_stories_add, null, ki6.M0(2131754377, null), null, aje.z8, aje.y8, new Runnable() { // from class: ml3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                ql3 ql3Var2 = ql3Var;
                                switch (b6) {
                                    case 0:
                                        ql3Var2.S0.presentFragment(yv1.ra(j2));
                                        break;
                                    case 1:
                                        nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        zm3 zm3Var2 = ql3Var2.S0;
                                        i10 = ((e) zm3Var2).currentAccount;
                                        sy6.e0(i10).S1(j2);
                                        zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        ql3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        ql3Var2.S0.presentFragment(yv1.ra(j2));
                                        break;
                                    default:
                                        ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (b22 != null && !b22.contact) {
                        i9 = ((e) zm3Var).currentAccount;
                        if (sy6.e0(i9).J(j)) {
                            z = true;
                            g16 g16Var2 = zm3Var.P0;
                            final byte b6 = 5;
                            g16Var2.l(R.drawable.msg_discussion, ki6.M0(2131745157, null), new Runnable() { // from class: ml3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b62) {
                                        case 0:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            sy6.e0(i10).S1(j2);
                                            zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ql3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            g16Var2.l(R.drawable.msg_openprofile, ki6.M0(2131747351, null), new Runnable() { // from class: ml3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b62) {
                                        case 0:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            sy6.e0(i10).S1(j2);
                                            zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ql3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            g16Var2.l(R.drawable.msg_channel, ki6.M0(!pe2.V(tubVar) ? 2131747376 : 2131747364, null), new Runnable() { // from class: ml3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b62) {
                                        case 0:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            sy6.e0(i10).S1(j2);
                                            zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ql3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            g16Var2.l(R.drawable.msg_mute, ki6.M0(2131747428, null), new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    qzc qzcVar = b22;
                                    String str3 = str2;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b10) {
                                        case 0:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            gj7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            zm3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            u41.b0(zm3Var2).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            zm3 zm3Var3 = ql3Var2.S0;
                                            i11 = ((e) zm3Var3).currentAccount;
                                            gj7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            zm3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            u41.b0(zm3Var3).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !l0 && j > 0);
                            g16Var2.H();
                            final byte b10 = 1;
                            g16Var2.l(R.drawable.msg_unmute, ki6.M0(2131747425, null), new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    qzc qzcVar = b22;
                                    String str3 = str2;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b102) {
                                        case 0:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            gj7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            zm3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            u41.b0(zm3Var2).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            zm3 zm3Var3 = ql3Var2.S0;
                                            i11 = ((e) zm3Var3).currentAccount;
                                            gj7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            zm3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            u41.b0(zm3Var3).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, l0 && j > 0);
                            g16Var2.H();
                            final byte b11 = 0;
                            g16Var2.l(R.drawable.msg_stories_stealth2, ki6.M0(2131743008, null), new Runnable() { // from class: ol3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wie wieVar;
                                    int i10;
                                    wie wieVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    ql3 ql3Var2 = ql3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            wrc wrcVar = gj7.w1(b6f.w0).S1().B;
                                            if (wrcVar != null) {
                                                i10 = ((e) zm3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < wrcVar.active_until_date) {
                                                    if (view2 instanceof yj3) {
                                                        zm3Var2.I0.i((yj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = ql3Var2.getContext();
                                            wieVar = ((e) zm3Var2).resourceProvider;
                                            gab gabVar = new gab(context, 0.0f, 1, wieVar);
                                            gabVar.n1 = new pl3(ql3Var2, view2, b14);
                                            zm3Var2.showDialog(gabVar);
                                            break;
                                        default:
                                            Context context2 = ql3Var2.getContext();
                                            zm3 zm3Var3 = ql3Var2.S0;
                                            wieVar2 = ((e) zm3Var3).resourceProvider;
                                            gab gabVar2 = new gab(context2, 0.0f, 1, wieVar2);
                                            gabVar2.n1 = new pl3(ql3Var2, view2, b13);
                                            zm3Var3.showDialog(gabVar2);
                                            break;
                                    }
                                }
                            }, T3 && j > 0 && p2 && K2 && !G);
                            g16Var2.H();
                            z2 = T3 && j > 0 && !p2 && K2 && !G;
                            String M0 = ki6.M0(2131743008, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: ol3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wie wieVar;
                                    int i10;
                                    wie wieVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    ql3 ql3Var2 = ql3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            wrc wrcVar = gj7.w1(b6f.w0).S1().B;
                                            if (wrcVar != null) {
                                                i10 = ((e) zm3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < wrcVar.active_until_date) {
                                                    if (view2 instanceof yj3) {
                                                        zm3Var2.I0.i((yj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = ql3Var2.getContext();
                                            wieVar = ((e) zm3Var2).resourceProvider;
                                            gab gabVar = new gab(context, 0.0f, 1, wieVar);
                                            gabVar.n1 = new pl3(ql3Var2, view2, b14);
                                            zm3Var2.showDialog(gabVar);
                                            break;
                                        default:
                                            Context context2 = ql3Var2.getContext();
                                            zm3 zm3Var3 = ql3Var2.S0;
                                            wieVar2 = ((e) zm3Var3).resourceProvider;
                                            gab gabVar2 = new gab(context2, 0.0f, 1, wieVar2);
                                            gabVar2.n1 = new pl3(ql3Var2, view2, b13);
                                            zm3Var3.showDialog(gabVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                g16Var = g16Var2;
                            } else {
                                g16Var2.a(R.drawable.msg_stories_stealth2, vo2Var, M0, null, aje.z8, aje.y8, runnable);
                                g16Var = g16Var2;
                            }
                            g16Var.H();
                            boolean z3 = z && !zm3Var.N3();
                            String M02 = ki6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            g16Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: ml3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b62) {
                                        case 0:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            sy6.e0(i10).S1(j2);
                                            zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ql3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            g16Var.H();
                            final byte b13 = 2;
                            g16Var.l(R.drawable.msg_unarchive, ki6.M0(2131743363, null), new Runnable() { // from class: ml3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b62) {
                                        case 0:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            sy6.e0(i10).S1(j2);
                                            zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ql3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && zm3Var.N3());
                            g16Var.H();
                            b = 3;
                            g16Var.l(R.drawable.msg_delete, ki6.M0(2131744201, null), new Runnable() { // from class: ml3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b62) {
                                        case 0:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zm3 zm3Var2 = ql3Var2.S0;
                                            i10 = ((e) zm3Var2).currentAccount;
                                            sy6.e0(i10).S1(j2);
                                            zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ql3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            ql3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    g16 g16Var22 = zm3Var.P0;
                    final byte b62 = 5;
                    g16Var22.l(R.drawable.msg_discussion, ki6.M0(2131745157, null), new Runnable() { // from class: ml3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            ql3 ql3Var2 = ql3Var;
                            switch (b622) {
                                case 0:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    sy6.e0(i10).S1(j2);
                                    zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ql3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    g16Var22.l(R.drawable.msg_openprofile, ki6.M0(2131747351, null), new Runnable() { // from class: ml3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            ql3 ql3Var2 = ql3Var;
                            switch (b622) {
                                case 0:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    sy6.e0(i10).S1(j2);
                                    zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ql3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    g16Var22.l(R.drawable.msg_channel, ki6.M0(!pe2.V(tubVar) ? 2131747376 : 2131747364, null), new Runnable() { // from class: ml3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            ql3 ql3Var2 = ql3Var;
                            switch (b622) {
                                case 0:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    sy6.e0(i10).S1(j2);
                                    zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ql3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    g16Var22.l(R.drawable.msg_mute, ki6.M0(2131747428, null), new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            qzc qzcVar = b22;
                            String str3 = str22;
                            ql3 ql3Var2 = ql3Var;
                            switch (b102) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    gj7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    zm3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    u41.b0(zm3Var2).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    zm3 zm3Var3 = ql3Var2.S0;
                                    i11 = ((e) zm3Var3).currentAccount;
                                    gj7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    zm3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    u41.b0(zm3Var3).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !l0 && j > 0);
                    g16Var22.H();
                    final byte b102 = 1;
                    g16Var22.l(R.drawable.msg_unmute, ki6.M0(2131747425, null), new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            qzc qzcVar = b22;
                            String str3 = str22;
                            ql3 ql3Var2 = ql3Var;
                            switch (b1022) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    gj7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    zm3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    u41.b0(zm3Var2).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    zm3 zm3Var3 = ql3Var2.S0;
                                    i11 = ((e) zm3Var3).currentAccount;
                                    gj7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    zm3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = qzcVar != null ? qzcVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    u41.b0(zm3Var3).V(Arrays.asList(qzcVar), nm.X2(ki6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, l0 && j > 0);
                    g16Var22.H();
                    final byte b112 = 0;
                    g16Var22.l(R.drawable.msg_stories_stealth2, ki6.M0(2131743008, null), new Runnable() { // from class: ol3
                        @Override // java.lang.Runnable
                        public final void run() {
                            wie wieVar;
                            int i10;
                            wie wieVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            ql3 ql3Var2 = ql3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    wrc wrcVar = gj7.w1(b6f.w0).S1().B;
                                    if (wrcVar != null) {
                                        i10 = ((e) zm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < wrcVar.active_until_date) {
                                            if (view2 instanceof yj3) {
                                                zm3Var2.I0.i((yj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = ql3Var2.getContext();
                                    wieVar = ((e) zm3Var2).resourceProvider;
                                    gab gabVar = new gab(context, 0.0f, 1, wieVar);
                                    gabVar.n1 = new pl3(ql3Var2, view2, b14);
                                    zm3Var2.showDialog(gabVar);
                                    break;
                                default:
                                    Context context2 = ql3Var2.getContext();
                                    zm3 zm3Var3 = ql3Var2.S0;
                                    wieVar2 = ((e) zm3Var3).resourceProvider;
                                    gab gabVar2 = new gab(context2, 0.0f, 1, wieVar2);
                                    gabVar2.n1 = new pl3(ql3Var2, view2, b132);
                                    zm3Var3.showDialog(gabVar2);
                                    break;
                            }
                        }
                    }, T3 && j > 0 && p2 && K2 && !G);
                    g16Var22.H();
                    if (T3) {
                    }
                    String M03 = ki6.M0(2131743008, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: ol3
                        @Override // java.lang.Runnable
                        public final void run() {
                            wie wieVar;
                            int i10;
                            wie wieVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            ql3 ql3Var2 = ql3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    wrc wrcVar = gj7.w1(b6f.w0).S1().B;
                                    if (wrcVar != null) {
                                        i10 = ((e) zm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < wrcVar.active_until_date) {
                                            if (view2 instanceof yj3) {
                                                zm3Var2.I0.i((yj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = ql3Var2.getContext();
                                    wieVar = ((e) zm3Var2).resourceProvider;
                                    gab gabVar = new gab(context, 0.0f, 1, wieVar);
                                    gabVar.n1 = new pl3(ql3Var2, view2, b14);
                                    zm3Var2.showDialog(gabVar);
                                    break;
                                default:
                                    Context context2 = ql3Var2.getContext();
                                    zm3 zm3Var3 = ql3Var2.S0;
                                    wieVar2 = ((e) zm3Var3).resourceProvider;
                                    gab gabVar2 = new gab(context2, 0.0f, 1, wieVar2);
                                    gabVar2.n1 = new pl3(ql3Var2, view2, b132);
                                    zm3Var3.showDialog(gabVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    g16Var.H();
                    if (z) {
                    }
                    String M022 = ki6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    g16Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: ml3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            ql3 ql3Var2 = ql3Var;
                            switch (b622) {
                                case 0:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    sy6.e0(i10).S1(j2);
                                    zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ql3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    g16Var.H();
                    final byte b132 = 2;
                    g16Var.l(R.drawable.msg_unarchive, ki6.M0(2131743363, null), new Runnable() { // from class: ml3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            ql3 ql3Var2 = ql3Var;
                            switch (b622) {
                                case 0:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    sy6.e0(i10).S1(j2);
                                    zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ql3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && zm3Var.N3());
                    g16Var.H();
                    b = 3;
                    g16Var.l(R.drawable.msg_delete, ki6.M0(2131744201, null), new Runnable() { // from class: ml3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            ql3 ql3Var2 = ql3Var;
                            switch (b622) {
                                case 0:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new rk3(ql3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zm3 zm3Var2 = ql3Var2.S0;
                                    i10 = ((e) zm3Var2).currentAccount;
                                    sy6.e0(i10).S1(j2);
                                    zm3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ql3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    ql3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    ql3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (zm3Var.U3) {
                    g16 g16Var3 = zm3Var.P0;
                    String M04 = ki6.M0(2131754377, null);
                    int i10 = aje.z8;
                    int i11 = aje.y8;
                    g16Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new pj3(ql3Var, b2));
                    zm3Var.P0.a(R.drawable.msg_stories_archive, null, ki6.M0(2131754076, null), null, i10, i11, new pj3(ql3Var, b3));
                    zm3Var.P0.a(R.drawable.msg_stories_saved, null, ki6.M0(2131745447, null), null, i10, i11, new pj3(ql3Var, b4));
                    b = 3;
                } else {
                    ql3 ql3Var2 = zm3Var.I0;
                    if (ql3Var2 != null) {
                        ql3Var2.n();
                    }
                }
                g16 g16Var4 = zm3Var.P0;
                g16Var4.i = b;
                g16Var4.d0(nm.M(-8.0f), nm.M(-10.0f));
                g16Var4.c0();
                return false;
            }
            oy0.H.a();
        }
        return false;
    }

    @Override // bh3
    public final void g(n59 n59Var) {
        v03 v03Var = (v03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        v03Var.b.set((v03) n59Var.get());
    }

    @Override // m7
    public final void h(int i) {
        do2 do2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            do2Var.a(i == 2);
        } else if (i == 3) {
            do2Var.b();
        }
    }

    @Override // po4
    public final void i(float f) {
        abf abfVar = ((vaf) this.b).b;
        if (abfVar.f == f) {
            return;
        }
        abfVar.f = f;
        abfVar.c(false);
    }

    @Override // we6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((bl) obj).s((n94) obj2);
                break;
            case 17:
                ((bl) obj).onSeekStarted((al) obj2);
                break;
            case 18:
                ((bl) obj).b((tb3) obj2);
                break;
            default:
                ((bl) obj).a((rz6) obj2);
                break;
        }
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bw2 bw2Var = (bw2) this.b;
        View view = (View) obj2;
        int i = ((d3f) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !bw2Var.b0;
                bw2Var.b0 = z;
                ((xfe) view).setChecked(z);
                return;
            }
            return;
        }
        qzc b2 = bw2Var.getMessagesController().b2(Long.valueOf(bw2Var.L));
        if (b2 == null || bw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw2Var.r, bw2Var.getParentActivity());
        String M0 = ki6.M0(2131751475, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131754056, null);
        alertDialog$Builder.j(ki6.M0(2131751521, null), new e92((Object) bw2Var, (Object) b2, (byte) 10));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // ey3
    public final void k() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // d6
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((sm3) this.b).S(canvas, f, rect, paint);
    }

    @Override // bva
    public final void m(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((m82) this.b).e;
        zt3 zt3Var = (zt3) dataAutoDownloadActivity.c.get(i);
        if (zt3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (zt3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (zt3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            au3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            au3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            au3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = gj7.w1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        au3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            kf9 kf9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            kg9 N = kf9Var.N(i6 + i10);
            if (N != null) {
                m82 m82Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                m82Var.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((g9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((h33) obj2).invoke(obj);
                break;
            case 9:
                ((i43) obj2).invoke(obj);
                break;
            case 10:
                ((i43) obj2).invoke(obj);
                break;
            case 11:
                ((i43) obj2).invoke(obj);
                break;
            default:
                ((z43) obj2).invoke(obj);
                break;
        }
    }

    @Override // ze9
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        String str;
        String str2;
        w37 w37Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        gn4 gn4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        nja b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        dn4 dn4Var = (dn4) un2Var.b(dn4.class);
        mn4 mn4Var = (mn4) un2Var.b(mn4.class);
        v28 q = un2Var.q(v03.class);
        v28 q2 = un2Var.q(xk.class);
        v28 q3 = un2Var.q(yn4.class);
        ExecutorService executorService = (ExecutorService) un2Var.i(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) un2Var.i(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) un2Var.i(crashlyticsRegistrar.c);
        dn4Var.a();
        Context context = dn4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        w37 w37Var2 = new w37(executorService, executorService2);
        ai4 ai4Var = new ai4();
        String str4 = ((fb0) zw8.a.b(context)).a;
        ai4Var.a = str4;
        File filesDir = context.getFilesDir();
        ai4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? ep2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ai4.c(file);
        ai4Var.c = file;
        File file2 = new File(file, "open-sessions");
        ai4.c(file2);
        ai4Var.d = file2;
        File file3 = new File(file, "reports");
        ai4.c(file3);
        ai4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        ai4.c(file4);
        ai4Var.f = file4;
        File file5 = new File(file, "native-reports");
        ai4.c(file5);
        ai4Var.h = file5;
        p83 p83Var = new p83(dn4Var);
        ms5 ms5Var = new ms5(context, packageName, mn4Var, p83Var);
        v03 v03Var = new v03(q);
        zk zkVar = new zk(q2);
        o03 o03Var = new o03(p83Var, ai4Var);
        go4 go4Var = go4.a;
        oia oiaVar = oia.a;
        go4 go4Var2 = go4.a;
        eo4 a = go4.a(oiaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + oiaVar + " already registered.");
        } else {
            a.b = o03Var;
            Log.d("FirebaseSessions", "Subscriber " + oiaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        pe1 pe1Var = new pe1(dn4Var, ms5Var, v03Var, p83Var, new yk(zkVar), new yk(zkVar), ai4Var, o03Var, new ph8((Object) q3, (byte) 8), w37Var2);
        w37 w37Var3 = (w37) pe1Var.n;
        dn4Var.a();
        String str6 = dn4Var.c.b;
        int e = ep2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = ep2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = ep2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = ep2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = ep2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            w37Var = w37Var3;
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
                    arrayList.add(new w21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    w37Var3 = w37Var3;
                }
                w37Var = w37Var3;
                str3 = str6;
            } else {
                w37Var = w37Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = h50.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            w21 w21Var = (w21) obj;
            String str7 = w21Var.a;
            String str8 = w21Var.b;
            String str9 = w21Var.c;
            int i9 = size;
            StringBuilder n = emb.n("Build id for ", str7, " on ", str8, ": ");
            n.append(str9);
            String sb2 = n.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        byte b2 = 28;
        String str10 = str3;
        try {
            ps a2 = ps.a(context, ms5Var, str10, string, arrayList, new fj2(context, (byte) 28));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            kl2 kl2Var = new kl2((byte) 22);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = ms5Var.d();
            q7i q7iVar = new q7i(b2);
            p77 p77Var = new p77((Object) q7iVar, (byte) 25);
            yu9 yu9Var = new yu9(ai4Var);
            Locale locale = Locale.US;
            yd3 yd3Var = new yd3(ss6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), kl2Var);
            String str14 = Build.MANUFACTURER;
            String str15 = ms5.h;
            String r = rh4.r(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = ep2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = ep2.e(context, "com.crashlytics.android.build_id", "string");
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
            wd1 wd1Var = new wd1(context, new hka(str10, r, replaceAll, replaceAll2, ms5Var, sb4.length() > 0 ? ep2.k(sb4) : null, str13, str12, du2.h(d != null ? 4 : i2)), q7iVar, p77Var, yu9Var, yd3Var, p83Var);
            AtomicReference atomicReference = (AtomicReference) wd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) wd1Var.g;
            byte b3 = 5;
            if (!((Context) wd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((hka) wd1Var.c).f) || (b = wd1Var.b(i2)) == null) {
                nja b4 = wd1Var.b(3);
                if (b4 != null) {
                    atomicReference2.set(b4);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b4);
                }
                p83 p83Var2 = (p83) wd1Var.f;
                Task task2 = p83Var2.h.getTask();
                synchronized (p83Var2.c) {
                    task = p83Var2.d.getTask();
                }
                onSuccessTask = or6.b(task2, task).onSuccessTask((d23) w37Var2.b, new ck9(wd1Var, w37Var2, b3));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new fn4(b3));
            ai4 ai4Var2 = (ai4) pe1Var.h;
            Context context2 = (Context) pe1Var.a;
            boolean c = ep2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", ep2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    vce.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new k71().a;
            try {
                byte b5 = 21;
                pe1Var.e = new fj2("crash_marker", ai4Var2, b5);
                pe1Var.d = new fj2("initialization_marker", ai4Var2, b5);
                w37 w37Var4 = w37Var;
                ai4 ai4Var3 = new ai4(str18, ai4Var2, w37Var4);
                fj2 fj2Var = new fj2(ai4Var2);
                byte b6 = 26;
                jf4 jf4Var = new jf4(new oya[]{new kl2(b6)});
                ((v28) ((ph8) pe1Var.m).b).a(new q78(b6));
                pe1Var.f = new s03((Context) pe1Var.a, (ms5) pe1Var.g, (p83) pe1Var.b, (ai4) pe1Var.h, (fj2) pe1Var.e, a2, ai4Var3, fj2Var, lia.d((Context) pe1Var.a, (ms5) pe1Var.g, (ai4) pe1Var.h, a2, fj2Var, ai4Var3, jf4Var, wd1Var, (dy3) pe1Var.c, (o03) pe1Var.k, (w37) pe1Var.n), (v03) pe1Var.l, (yk) pe1Var.j, (o03) pe1Var.k, (w37) pe1Var.n);
                fj2 fj2Var2 = (fj2) pe1Var.d;
                boolean exists = new File((File) ((ai4) fj2Var2.c).c, (String) fj2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((d23) w37Var4.b).a.submit(new sl(pe1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                s03 s03Var = (s03) pe1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((d23) s03Var.e.b).a(new yw2(s03Var, str18, b3));
                c23 c23Var = new c23(new yu9((Object) s03Var, (byte) 25), wd1Var, defaultUncaughtExceptionHandler, s03Var.j);
                s03Var.n = c23Var;
                Thread.setDefaultUncaughtExceptionHandler(c23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((s03) pe1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((d23) w37Var4.b).a(new t03(pe1Var, wd1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    pe1Var.b(wd1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                pe1Var.f = null;
            }
            gn4Var = new gn4(pe1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            gn4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n2 = vs8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n2, null);
            }
        }
        return gn4Var;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((q03) this.b).call();
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ((ng2) this.b).run();
    }

    @Override // ze9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ zn2(al alVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bva
    public final void o() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
