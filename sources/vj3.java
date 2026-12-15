// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                om3 om3Var = (om3) this.b;
                vy0[] vy0VarArr = (vy0[]) this.c;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                }
                bm.g3(new nj3(om3Var, (byte) 27), 300L);
                break;
            case 1:
                om3 om3Var2 = (om3) this.b;
                om3Var2.getMessagesController().c((ArrayList) this.c, (om3Var2.Y2 == 0 && om3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 2:
                xk3 xk3Var = (xk3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                om3 om3Var3 = xk3Var.a;
                om3Var3.J2 = null;
                eoa eoaVar = om3Var3.I2;
                if (eoaVar != null && eoaVar.h) {
                    eoaVar.e(charSequence, false);
                    break;
                }
                break;
            case 3:
                ll3 ll3Var = (ll3) this.b;
                e[] eVarArr = (e[]) this.c;
                ll3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 4:
                fm3 fm3Var = (fm3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                om3 om3Var4 = fm3Var.b;
                boolean z = om3Var4.J4(om3Var4.f0[0]) && !om3Var4.U1;
                om3Var4.V4(true, true);
                om3Var4.I2();
                if (z && om3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = om3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && om3Var4.I4(om3Var4.f0[0], dialog)) {
                            om3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        om3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (om3Var4.getMessagesController().v2(j2) || om3Var4.getMessagesController().C2(j2)) {
                        oj7 messagesController = om3Var4.getMessagesController();
                        cm7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new bh2((Object) messagesStorage, j, (Object) new qg7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    om3Var4.getMessagesController().w3(j, 0L);
                    int i3 = dialog2.top_message;
                    om3Var4.getMessagesController().r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 5:
                ((fm3) this.b).c((ti7) this.c);
                break;
            case 6:
                en3 en3Var = (en3) this.b;
                TLObject tLObject = (TLObject) this.c;
                an3 an3Var = en3Var.b;
                ArrayList arrayList2 = en3Var.h;
                int i4 = en3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    oj7.s1(i4).k4(popularappbots.users, false);
                    cm7.a0(i4).q1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    en3Var.g = str;
                    en3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    en3Var.f = currentTimeMillis;
                    if (!en3Var.i) {
                        en3Var.i = true;
                        String str2 = en3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = gaf.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        cm7 a0 = cm7.a0(i4);
                        a0.a.b(new wg7((Object) en3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    en3Var.c = false;
                    an3Var.run();
                    break;
                } else {
                    en3Var.g = null;
                    en3Var.e = true;
                    en3Var.c = false;
                    an3Var.run();
                    break;
                }
            case 7:
                lo3 lo3Var = (lo3) this.b;
                View view = (View) this.c;
                lo3Var.n0 = false;
                lo3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 8:
                f6a f6aVar = (f6a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = f6aVar.t0;
                ArrayList arrayList4 = f6aVar.L;
                f6aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        f6aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    oj7.s1(i6).k4(tL_contacts_sponsoredPeers.users, true);
                    oj7.s1(i6).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    f6aVar.f();
                    break;
                }
                break;
            case 9:
                f6a f6aVar2 = (f6a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                f6aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    cm7.a0(f6aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 10:
                ((ro3) this.b).b((ArrayList) this.c);
                break;
            case 11:
                ((to3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 12:
                boolean[] zArr = (boolean[]) this.b;
                ip3 ip3Var = (ip3) this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    ip3Var.a(null, null, true);
                    break;
                }
                break;
            case 13:
                boolean[] zArr2 = (boolean[]) this.b;
                jhb jhbVar = (jhb) this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    jhbVar.a(null, null, true);
                    break;
                }
                break;
            case 14:
                qp3 qp3Var = (qp3) this.b;
                xq3 xq3Var = (xq3) this.c;
                byte[] bArr = new byte[3200];
                while (!qp3Var.d) {
                    int read = qp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            cg4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        qp3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        xq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 15:
                ((zp3) this.b).c((uo3) this.c);
                break;
            case 16:
                zp3 zp3Var = (zp3) this.b;
                cr3 cr3Var = (cr3) this.c;
                if (zp3Var.G == cr3Var && zp3Var.r == 1) {
                    cr3Var.o();
                    break;
                }
                break;
            case 17:
                ((ah2) this.b).a((uo3) this.c);
                break;
            case 18:
                bm.f3(new f33(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 19:
                cr3 cr3Var2 = (cr3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!cr3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 20:
                vr3 vr3Var = (vr3) this.b;
                ur3 ur3Var = (ur3) this.c;
                vr3Var.g--;
                SparseIntArray sparseIntArray = vr3Var.b;
                int i10 = sparseIntArray.get(ur3Var.index) - 1;
                int i11 = ur3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    vr3Var.c.remove(ur3Var);
                    vr3Var.a.add(ur3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 21:
                lw3 lw3Var = (lw3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                bm.f3(new vj3(lw3Var, decodeFile, (byte) 22));
                break;
            case 22:
                ((lw3) this.b).setImage((Bitmap) this.c);
                break;
            case 23:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.F1;
                editTextBoldCursor.p0.draw(canvas2);
                break;
            case 24:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 25:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            case 26:
                vy3 vy3Var = (vy3) this.b;
                db7 db7Var = (db7) this.c;
                gw1 gw1Var = vy3Var.a;
                seb sebVar = new seb(gw1Var.getParentActivity(), vy3Var.a, db7.k1(db7Var.k), null, gw1Var.a0, gw1Var.getResourceProvider());
                boolean U7 = gw1Var.U7();
                sebVar.g0 = U7;
                sebVar.h = U7;
                gw1Var.showDialog(sebVar);
                break;
            case 27:
                iz3 iz3Var = (iz3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                kz3 kz3Var = iz3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    b04 b04Var = kz3Var.r;
                    int i12 = b04.y1;
                    oj7.s1(b04Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    oj7.s1(b04Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    cm7.a0(b04Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                iz3Var.n = true;
                iz3Var.F();
                break;
            case 28:
                oj7.s1(((x04) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                break;
            default:
                oj7.s1(((l34) this.b).a.d1).w5((TLRPC.EmojiStatus) this.c, null);
                break;
        }
    }
}
