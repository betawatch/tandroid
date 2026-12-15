// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements vd, ew2, omc, cp7, mmc, jy6, mqb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // ew2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        jja jjaVar;
        a47 a47Var = (a47) this.c;
        x27 x27Var = (x27) this.d;
        try {
            jjaVar = (jja) ((le6) obj).get();
            a7f.l(jjaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            zpd.g("MediaSessionStub", "Session operation failed", e);
            jjaVar = new jja(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            zpd.g("MediaSessionStub", "Session operation cancelled", e2);
            jjaVar = new jja(1);
        } catch (ExecutionException e3) {
            e = e3;
            zpd.g("MediaSessionStub", "Session operation failed", e);
            jjaVar = new jja(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        t57.W(a47Var, x27Var, this.b, jjaVar);
    }

    @Override // cp7
    public final void b(Canvas canvas) {
        yt9 yt9Var = (yt9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = yt9Var.E;
        StaticLayout staticLayout = yt9Var.b;
        ArrayList arrayList = yt9Var.x;
        zya.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        lza.a(canvas, yt9Var.b);
        bn.drawAnimatedEmojis(canvas, yt9Var.b, yt9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // mmc
    public final void h(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = xa7.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        de deVar = new de(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = my6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = my6.c0(document, str);
        ConnectionsManager.getInstance(wkc.t0).sendRequest(tL_stickers_addStickerToSet, new nv0((Object) deVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            deVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // jy6
    public final void i(String str, ArrayList arrayList) {
        seb sebVar = (seb) this.c;
        HashMap hashMap = (HashMap) this.d;
        teb tebVar = sebVar.a;
        int i = tebVar.Q;
        HashMap hashMap2 = tebVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((iy6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    sebVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        tebVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                tebVar.f();
            }
        }
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((jt7) this.c).e1(this.b, (ft7) this.d, (zhc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // mqb
    public final Object m() {
        kb0 kb0Var = (kb0) this.c;
        ((jp3) kb0Var.d).C((cc0) this.d, this.b + 1, false);
        return null;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) obj2;
                ul7 ul7Var = (ul7) obj;
                String trim = ckVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    ul7Var.a(trim);
                    deVar.dismiss();
                    break;
                } else {
                    bm.C3(ckVar);
                    break;
                }
                break;
            case 1:
                t51 t51Var = (t51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = t51Var.getText().toString();
                if (obj3.length() <= 32) {
                    a61 d = a61.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    deVar.dismiss();
                    break;
                } else {
                    bm.C3(t51Var);
                    break;
                }
            case 2:
                gw1 gw1Var = (gw1) obj2;
                gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                e41 B = m41.B(gw1Var, true, null, null, gw1Var.Ga);
                B.j();
                i31 i31Var = B.e;
                i31Var.postDelayed(new s21(i31Var, (byte) 2), 550L);
                break;
            case 3:
                ((gw1) obj2).z9(i2, (xa7) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).l0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                sf5 sf5Var = ((pe5) obj2).n1.b;
                sf5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                bm.w1(editTextBoldCursor);
                sf5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.D1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && bm.K1((e) o40.h(1, arrayList))) {
                    lj6 lj6Var = new lj6(0);
                    lj6Var.M0 = new qh((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(lj6Var);
                    break;
                }
                break;
            case 8:
                ((lj6) obj2).J0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                z0d.P0(i2, (rxb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).s0((ly7) obj, i2);
                break;
            case 15:
                c5a c5aVar = (c5a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = c5aVar.getText().toString();
                if (obj4.length() <= 12) {
                    ij7.s1(i2).x4(ud9.d(reaction), obj4);
                    deVar.dismiss();
                    break;
                } else {
                    bm.C3(c5aVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).l0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ wf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
