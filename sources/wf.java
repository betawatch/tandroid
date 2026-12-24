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
import org.telegram.tlgen.TLMethod_stickers_addStickerToSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements vd, cw2, aqc, kq7, ypc, rz6, ftb, NativeInstance.PayloadCallback {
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
    @Override // cw2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        mla mlaVar;
        i57 i57Var = (i57) this.c;
        g47 g47Var = (g47) this.d;
        try {
            mlaVar = (mla) ((cf6) obj).get();
            vaf.l(mlaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            rtd.g("MediaSessionStub", "Session operation failed", e);
            mlaVar = new mla(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            rtd.g("MediaSessionStub", "Session operation cancelled", e2);
            mlaVar = new mla(1);
        } catch (ExecutionException e3) {
            e = e3;
            rtd.g("MediaSessionStub", "Session operation failed", e);
            mlaVar = new mla(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        c77.W(i57Var, g47Var, this.b, mlaVar);
    }

    @Override // kq7
    public final void b(Canvas canvas) {
        zv9 zv9Var = (zv9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = zv9Var.E;
        StaticLayout staticLayout = zv9Var.b;
        ArrayList arrayList = zv9Var.x;
        d1b.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        n1b.a(canvas, zv9Var.b);
        bn.drawAnimatedEmojis(canvas, zv9Var.b, zv9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // rz6
    public final void c(String str, ArrayList arrayList) {
        tgb tgbVar = (tgb) this.c;
        HashMap hashMap = (HashMap) this.d;
        ugb ugbVar = tgbVar.a;
        int i = ugbVar.Q;
        HashMap hashMap2 = ugbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((qz6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    tgbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        ugbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                ugbVar.f();
            }
        }
    }

    @Override // ypc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String W = fc7.W(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(W) ? "😀" : W;
        de deVar = new de(3, null, context);
        TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = new TLMethod_stickers_addStickerToSet();
        tLMethod_stickers_addStickerToSet.stickerset = uz6.c0(tL_messages_stickerSet.set);
        tLMethod_stickers_addStickerToSet.sticker = uz6.d0(document, str);
        ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_stickers_addStickerToSet, new jv0((Object) deVar, i, (Object) document, obj, (Object) tLMethod_stickers_addStickerToSet, (byte) 13));
        try {
            deVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((su7) this.c).b1(this.b, (ou7) this.d, (ykc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // ftb
    public final Object n() {
        kb0 kb0Var = (kb0) this.c;
        ((ue3) kb0Var.d).D((cc0) this.d, this.b + 1, false);
        return null;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) obj2;
                cn7 cn7Var = (cn7) obj;
                String trim = ckVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    cn7Var.a(trim);
                    deVar.dismiss();
                    break;
                } else {
                    bm.D3(ckVar);
                    break;
                }
                break;
            case 1:
                q51 q51Var = (q51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = q51Var.getText().toString();
                if (obj3.length() <= 32) {
                    x51 d = x51.d(i2);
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
                    bm.D3(q51Var);
                    break;
                }
            case 2:
                zv1 zv1Var = (zv1) obj2;
                zv1Var.getMessagesController().O3(zv1Var.e, zv1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                b41 B = j41.B(zv1Var, true, null, null, zv1Var.Ia);
                B.j();
                f31 f31Var = B.e;
                f31Var.postDelayed(new p21(f31Var, (byte) 2), 550L);
                break;
            case 3:
                ((zv1) obj2).B9(i2, (fc7) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).k0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                jg5 jg5Var = ((ff5) obj2).n1.b;
                jg5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                bm.x1(editTextBoldCursor);
                jg5Var.Y0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && bm.L1((e) o40.h(1, arrayList))) {
                    ck6 ck6Var = new ck6(0);
                    ck6Var.M0 = new qh((Object) hashMap, i2, (byte) 8);
                    launchActivity.u0(ck6Var);
                    break;
                }
                break;
            case 8:
                ((ck6) obj2).J0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                s4d.P0(i2, (k0c) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).s0((uz7) obj, i2);
                break;
            case 15:
                e7a e7aVar = (e7a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = e7aVar.getText().toString();
                if (obj4.length() <= 12) {
                    pk7.u1(i2).z4(vf9.d(reaction), obj4);
                    deVar.dismiss();
                    break;
                } else {
                    bm.D3(e7aVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).k0(i2, (boolean[]) obj);
                break;
        }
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
