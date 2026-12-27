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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements ve, fy2, ohe, kw7, mhe, n57, v0c, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wg(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // fy2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        usa usaVar;
        ab7 ab7Var = (ab7) this.c;
        z97 z97Var = (z97) this.d;
        try {
            usaVar = (usa) ((xk6) obj).get();
            i4h.l(usaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            rmf.h("MediaSessionStub", "Session operation failed", e);
            usaVar = new usa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            rmf.h("MediaSessionStub", "Session operation cancelled", e2);
            usaVar = new usa(1);
        } catch (ExecutionException e3) {
            e = e3;
            rmf.h("MediaSessionStub", "Session operation failed", e);
            usaVar = new usa(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        uc7.W(ab7Var, z97Var, this.b, usaVar);
    }

    @Override // kw7
    public final void b(Canvas canvas) {
        l2a l2aVar = (l2a) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = l2aVar.H;
        StaticLayout staticLayout = l2aVar.b;
        ArrayList arrayList = l2aVar.x;
        r8b.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        b9b.a(canvas, l2aVar.b);
        ao.drawAnimatedEmojis(canvas, l2aVar.b, l2aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // n57
    public final void c(String str, ArrayList arrayList) {
        hob hobVar = (hob) this.c;
        HashMap hashMap = (HashMap) this.d;
        iob iobVar = hobVar.a;
        int i = iobVar.T;
        HashMap hashMap2 = iobVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((m57) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    hobVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        iobVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                iobVar.f();
            }
        }
    }

    @Override // v0c
    public final Object f() {
        tc0 tc0Var = (tc0) this.c;
        ((t63) tc0Var.d).A((ld0) this.d, this.b + 1, false);
        return null;
    }

    @Override // mhe
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String W = vh7.W(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(W) ? "😀" : W;
        df dfVar = new df(3, null, context);
        shd shdVar = new shd();
        shdVar.stickerset = q57.c0(tL_messages_stickerSet.set);
        shdVar.sticker = q57.d0(document, str);
        ConnectionsManager.getInstance(mfe.w0).sendRequest(shdVar, new vw0((Object) dfVar, i, (Object) document, obj, (Object) shdVar, (byte) 13));
        try {
            dfVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((y08) this.c).i1(this.b, (u08) this.d, (lce) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                cl clVar = (cl) obj2;
                ys7 ys7Var = (ys7) obj;
                String trim = clVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    ys7Var.a(trim);
                    dfVar.dismiss();
                    break;
                } else {
                    an.E3(clVar);
                    break;
                }
                break;
            case 1:
                e71 e71Var = (e71) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = e71Var.getText().toString();
                if (obj3.length() <= 32) {
                    l71 d = l71.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    dfVar.dismiss();
                    break;
                } else {
                    an.E3(e71Var);
                    break;
                }
            case 2:
                rx1 rx1Var = (rx1) obj2;
                rx1Var.getMessagesController().S3(rx1Var.e, rx1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                q51 B = x51.B(rx1Var, true, null, null, rx1Var.Na);
                B.j();
                u41 u41Var = B.e;
                u41Var.postDelayed(new e41(u41Var, (byte) 2), 550L);
                break;
            case 3:
                ((rx1) obj2).N9(i2, (vh7) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).s0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                pl5 pl5Var = ((mk5) obj2).q1.b;
                pl5Var.S2.C(i2, editTextBoldCursor.getText().toString());
                an.x1(editTextBoldCursor);
                pl5Var.Y0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && an.L1((e) w50.g(1, arrayList))) {
                    xp6 xp6Var = new xp6(0);
                    xp6Var.P0 = new qi((Object) hashMap, i2, (byte) 10);
                    launchActivity.u0(xp6Var);
                    break;
                }
                break;
            case 8:
                ((xp6) obj2).Q0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                pxe.Y0(i2, (krd) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).z0((c68) obj, i2);
                break;
            case 15:
                gea geaVar = (gea) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = geaVar.getText().toString();
                if (obj4.length() <= 12) {
                    kq7.w1(i2).D4(jm9.d(reaction), obj4);
                    dfVar.dismiss();
                    break;
                } else {
                    an.E3(geaVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).s0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ wg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wg(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
