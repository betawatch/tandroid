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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf implements wd, kx2, wvc, dv7, uvc, i47, azb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // kx2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        lra lraVar;
        w97 w97Var = (w97) this.c;
        v87 v87Var = (v87) this.d;
        try {
            lraVar = (lra) ((uj6) obj).get();
            nif.l(lraVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            v0e.h("MediaSessionStub", "Session operation failed", e);
            lraVar = new lra(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            v0e.h("MediaSessionStub", "Session operation cancelled", e2);
            lraVar = new lra(1);
        } catch (ExecutionException e3) {
            e = e3;
            v0e.h("MediaSessionStub", "Session operation failed", e);
            lraVar = new lra(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        pb7.W(w97Var, v87Var, this.b, lraVar);
    }

    @Override // dv7
    public final void b(Canvas canvas) {
        c1a c1aVar = (c1a) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = c1aVar.H;
        StaticLayout staticLayout = c1aVar.b;
        ArrayList arrayList = c1aVar.x;
        b7b.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        l7b.a(canvas, c1aVar.b);
        cn.drawAnimatedEmojis(canvas, c1aVar.b, c1aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // i47
    public final void c(String str, ArrayList arrayList) {
        rmb rmbVar = (rmb) this.c;
        HashMap hashMap = (HashMap) this.d;
        smb smbVar = rmbVar.a;
        int i = smbVar.T;
        HashMap hashMap2 = smbVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((h47) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    rmbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        smbVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                smbVar.f();
            }
        }
    }

    @Override // uvc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = ug7.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        ee eeVar = new ee(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = l47.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = l47.c0(document, str);
        ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_stickers_addStickerToSet, new bw0((Object) eeVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            eeVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // azb
    public final Object i() {
        vb0 vb0Var = (vb0) this.c;
        ((re3) vb0Var.d).C((nc0) this.d, this.b + 1, false);
        return null;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((pz7) this.c).l1(this.b, (lz7) this.d, (zqc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                dk dkVar = (dk) obj2;
                qr7 qr7Var = (qr7) obj;
                String trim = dkVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    qr7Var.a(trim);
                    eeVar.dismiss();
                    break;
                } else {
                    cm.C3(dkVar);
                    break;
                }
                break;
            case 1:
                k61 k61Var = (k61) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = k61Var.getText().toString();
                if (obj3.length() <= 32) {
                    r61 d = r61.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    eeVar.dismiss();
                    break;
                } else {
                    cm.C3(k61Var);
                    break;
                }
            case 2:
                zw1 zw1Var = (zw1) obj2;
                zw1Var.getMessagesController().M3(zw1Var.e, zw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                w41 B = d51.B(zw1Var, true, null, null, zw1Var.Ka);
                B.j();
                a41 a41Var = B.e;
                a41Var.postDelayed(new k31(a41Var, (byte) 2), 550L);
                break;
            case 3:
                ((zw1) obj2).G9(i2, (ug7) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).r0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                rk5 rk5Var = ((nj5) obj2).q1.b;
                rk5Var.S2.C(i2, editTextBoldCursor.getText().toString());
                cm.w1(editTextBoldCursor);
                rk5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && cm.K1((e) y40.g(1, arrayList))) {
                    vo6 vo6Var = new vo6(0);
                    vo6Var.P0 = new rh((Object) hashMap, i2, (byte) 11);
                    launchActivity.t0(vo6Var);
                    break;
                }
                break;
            case 8:
                ((vo6) obj2).Q0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                vbd.W0(i2, (f6c) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).y0((s48) obj, i2);
                break;
            case 15:
                zca zcaVar = (zca) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = zcaVar.getText().toString();
                if (obj4.length() <= 12) {
                    ep7.s1(i2).x4(vk9.d(reaction), obj4);
                    eeVar.dismiss();
                    break;
                } else {
                    cm.C3(zcaVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).r0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ xf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ xf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
