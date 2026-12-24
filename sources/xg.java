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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements we, ny2, iyc, ow7, gyc, u57, c1c, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xg(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // ny2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        cta ctaVar;
        ib7 ib7Var = (ib7) this.c;
        ha7 ha7Var = (ha7) this.d;
        try {
            ctaVar = (cta) ((dl6) obj).get();
            alf.l(ctaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            j3e.h("MediaSessionStub", "Session operation failed", e);
            ctaVar = new cta(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            j3e.h("MediaSessionStub", "Session operation cancelled", e2);
            ctaVar = new cta(1);
        } catch (ExecutionException e3) {
            e = e3;
            j3e.h("MediaSessionStub", "Session operation failed", e);
            ctaVar = new cta(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        cd7.W(ib7Var, ha7Var, this.b, ctaVar);
    }

    @Override // ow7
    public final void b(Canvas canvas) {
        s2a s2aVar = (s2a) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = s2aVar.H;
        StaticLayout staticLayout = s2aVar.b;
        ArrayList arrayList = s2aVar.x;
        y8b.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        i9b.a(canvas, s2aVar.b);
        co.drawAnimatedEmojis(canvas, s2aVar.b, s2aVar.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // u57
    public final void c(String str, ArrayList arrayList) {
        oob oobVar = (oob) this.c;
        HashMap hashMap = (HashMap) this.d;
        pob pobVar = oobVar.a;
        int i = pobVar.T;
        HashMap hashMap2 = pobVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((t57) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    oobVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        pobVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                pobVar.f();
            }
        }
    }

    @Override // gyc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String W = fi7.W(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(W) ? "😀" : W;
        ef efVar = new ef(3, null, context);
        TLMethod_stickers_addStickerToSet tLMethod_stickers_addStickerToSet = new TLMethod_stickers_addStickerToSet();
        tLMethod_stickers_addStickerToSet.stickerset = x57.c0(tL_messages_stickerSet.set);
        tLMethod_stickers_addStickerToSet.sticker = x57.d0(document, str);
        ConnectionsManager.getInstance(hwc.w0).sendRequest(tLMethod_stickers_addStickerToSet, new ax0((Object) efVar, i, (Object) document, obj, (Object) tLMethod_stickers_addStickerToSet, (byte) 13));
        try {
            efVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((c18) this.c).i1(this.b, (y08) this.d, (htc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // c1c
    public final Object n() {
        vc0 vc0Var = (vc0) this.c;
        ((b73) vc0Var.d).A((nd0) this.d, this.b + 1, false);
        return null;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                dl dlVar = (dl) obj2;
                ct7 ct7Var = (ct7) obj;
                String trim = dlVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    ct7Var.a(trim);
                    efVar.dismiss();
                    break;
                } else {
                    cn.D3(dlVar);
                    break;
                }
                break;
            case 1:
                k71 k71Var = (k71) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = k71Var.getText().toString();
                if (obj3.length() <= 32) {
                    r71 d = r71.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    efVar.dismiss();
                    break;
                } else {
                    cn.D3(k71Var);
                    break;
                }
            case 2:
                yx1 yx1Var = (yx1) obj2;
                yx1Var.getMessagesController().Q3(yx1Var.e, yx1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                w51 B = d61.B(yx1Var, true, null, null, yx1Var.Ma);
                B.j();
                a51 a51Var = B.e;
                a51Var.postDelayed(new k41(a51Var, (byte) 2), 550L);
                break;
            case 3:
                ((yx1) obj2).J9(i2, (fi7) obj);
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
                yl5 yl5Var = ((vk5) obj2).q1.b;
                yl5Var.S2.C(i2, editTextBoldCursor.getText().toString());
                cn.x1(editTextBoldCursor);
                yl5Var.Y0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.J1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && cn.L1((e) y50.g(1, arrayList))) {
                    eq6 eq6Var = new eq6(0);
                    eq6Var.P0 = new ri((Object) hashMap, i2, (byte) 10);
                    launchActivity.u0(eq6Var);
                    break;
                }
                break;
            case 8:
                ((eq6) obj2).Q0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                ied.W0(i2, (h8c) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).z0((h68) obj, i2);
                break;
            case 15:
                oea oeaVar = (oea) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = oeaVar.getText().toString();
                if (obj4.length() <= 12) {
                    pq7.v1(i2).B4(pm9.d(reaction), obj4);
                    efVar.dismiss();
                    break;
                } else {
                    cn.D3(oeaVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).r0(i2, (boolean[]) obj);
                break;
        }
    }

    public /* synthetic */ xg(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ xg(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
