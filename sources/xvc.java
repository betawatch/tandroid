// default package

import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class xvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xvc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                dwc dwcVar = (dwc) this.b;
                uvc uvcVar = (uvc) this.c;
                if (dwcVar.c == 0 && dwcVar.L == uvcVar && uvcVar.R) {
                    uvcVar.R = false;
                    uvcVar.f0 = -1;
                    uvcVar.invalidate();
                    return;
                }
                return;
            case 1:
                dwc dwcVar2 = (dwc) this.b;
                n7 n7Var = (n7) this.c;
                if (dwcVar2.Y == n7Var) {
                    am.H3(n7Var);
                    return;
                }
                return;
            case 2:
                dwc dwcVar3 = (dwc) this.b;
                String str = (String) this.c;
                dwcVar3.k0 = false;
                if (dwcVar3.c == 0) {
                    uvc uvcVar2 = dwcVar3.L;
                    if (uvcVar2 != null) {
                        uvcVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str == null || str.trim().isEmpty()) {
                    lf4.b("VoiceLive: field: style failed");
                    uvc uvcVar3 = dwcVar3.L;
                    if (uvcVar3 != null) {
                        uvcVar3.setBusy(false);
                        return;
                    }
                    return;
                }
                dwcVar3.g0 = str.trim();
                dwcVar3.h0 = dwcVar3.b().size();
                uvc uvcVar4 = dwcVar3.L;
                if (uvcVar4 != null) {
                    uvcVar4.setRevertShown(true);
                    dwcVar3.L.setRebuildNext(true);
                }
                dwcVar3.p();
                uvc uvcVar5 = dwcVar3.L;
                if (uvcVar5 != null) {
                    uvcVar5.setRebuildNext(false);
                    dwcVar3.L.setBusy(false);
                    return;
                }
                return;
            case 3:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 4:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((qkc) this.c);
                return;
            case 5:
                bxc bxcVar = (bxc) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                sxa sxaVar = (sxa) bxcVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new xvc(sxaVar, atomicBoolean, (byte) 6), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 6:
                sxa sxaVar2 = (sxa) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (sxaVar2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) sxaVar2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 7:
                qkc qkcVar = (qkc) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                qkcVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 8:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(jh6.M0(2131748506, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new sg6(am.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 9:
                ((ol5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 10:
                yq7[] yq7VarArr = (yq7[]) this.b;
                yq7VarArr[0].setOnDismissListener(new uh8((TLRPC.User) this.c, (byte) 17));
                yq7VarArr[0].dismiss();
                return;
            case 11:
                ((ny0) this.b).a((Canvas) this.c);
                return;
            case 12:
                ((qzc) this.b).e((Canvas) this.c);
                return;
            case 13:
                ((qzc) this.b).f((Canvas) this.c);
                return;
            case 14:
                ((ViewGroup) this.c).removeView(((b0d) this.b).h);
                return;
            case 15:
                d0d d0dVar = (d0d) this.b;
                f0d f0dVar = (f0d) this.c;
                d0dVar.getClass();
                try {
                    EGLDisplay eGLDisplay = d0dVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = d0dVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, d0dVar.j);
                        EGLSurface eGLSurface2 = f0dVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(d0dVar.i, eGLSurface2);
                        }
                        f0dVar.h = EGL14.EGL_NO_SURFACE;
                        if (d0dVar.f.length == 0) {
                            d0dVar.b();
                        }
                    }
                    return;
                } finally {
                    f0dVar.b.release();
                }
            case 16:
                ((xkc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 17:
                k1d k1dVar = (k1d) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (k1dVar.b1 || userFull == null) {
                    return;
                }
                k1dVar.D1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                k1dVar.d(cardVar);
                return;
            case 18:
                n1d n1dVar = (n1d) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof hzc) {
                    n1dVar.getClass();
                    if (m41.a(eVar)) {
                        m41.b0(eVar).I(R.raw.contact_check, jh6.M0(2131742658, null), jh6.M0(2131742657, null)).j();
                    }
                }
                n1dVar.finishFragment();
                return;
            case 19:
                t1d t1dVar = (t1d) this.b;
                w85 w85Var = (w85) this.c;
                t1dVar.getClass();
                w85Var.C();
                t1dVar.a.h3.O(true);
                return;
            case 20:
                t1d t1dVar2 = (t1d) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t1dVar2.getResourceProvider(), t1dVar2.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131742701, null);
                alertDialog$Builder.a.U = jh6.M0(2131742703, null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131742706, null), new n4a(t1dVar2, cVar, (byte) 27));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                ce[] ceVarArr = (ce[]) this.b;
                Runnable runnable = (Runnable) this.c;
                ceVarArr[0].dismiss();
                runnable.run();
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((c3d) this.b).h);
                return;
            case 23:
                u4d u4dVar = (u4d) this.b;
                int[] iArr = (int[]) this.c;
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 == 0) {
                    u4dVar.a.F0(true);
                    return;
                }
                return;
            case 24:
                z4d z4dVar = (z4d) this.b;
                String str2 = (String) this.c;
                z4dVar.d.clear();
                z4dVar.e.clear();
                z4dVar.f = true;
                z4dVar.F(str2, "", true);
                z4dVar.h = str2;
                z4dVar.f();
                z4dVar.E = null;
                return;
            case 25:
                z4d z4dVar2 = (z4d) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                WallpapersListActivity wallpapersListActivity = z4dVar2.F;
                i = ((e) wallpapersListActivity).currentAccount;
                li7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                i2 = ((e) wallpapersListActivity).currentAccount;
                li7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                wallpapersListActivity.getMessagesStorage().o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str3 = z4dVar2.y;
                z4dVar2.y = null;
                z4dVar2.F(str3, "", false);
                return;
            case 26:
                int[] iArr2 = (int[]) this.b;
                ConnectionsManager connectionsManager = (ConnectionsManager) this.c;
                int i4 = iArr2[0];
                if (i4 != 0) {
                    connectionsManager.cancelRequest(i4, true);
                    iArr2[0] = 0;
                    return;
                }
                return;
            case 27:
                ((su) this.b).g0.a((Integer) this.c);
                return;
            case 28:
                c8 c8Var = (c8) this.b;
                c8Var.setEnabled(((n6d) this.c).b() != null);
                c8Var.animate().alpha(c8Var.isEnabled() ? 1.0f : 0.5f);
                return;
            default:
                f6d f6dVar = (f6d) this.b;
                String str4 = (String) this.c;
                li7 messagesController = f6dVar.getMessagesController();
                messagesController.getClass();
                TL_account.toggleWebBrowserSettingsException togglewebbrowsersettingsexception = new TL_account.toggleWebBrowserSettingsException();
                togglewebbrowsersettingsexception.url = str4;
                togglewebbrowsersettingsexception.delete = true;
                messagesController.getConnectionsManager().sendRequestTyped(togglewebbrowsersettingsexception, new rd7(messagesController, (byte) 2));
                f6dVar.a.h3.O(true);
                return;
        }
    }
}
