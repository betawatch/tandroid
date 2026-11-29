// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ye3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((ze3) ((si2) this.b).c).i.a((ijc) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                mf3 mf3Var = (mf3) ((jcd) this.c).b;
                try {
                    mf3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    mf3Var.l(e);
                    return;
                }
            case 2:
                ((bl3) this.b).e4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 3:
                bl3 bl3Var = (bl3) this.b;
                my0[] my0VarArr = (my0[]) this.c;
                my0 my0Var = my0VarArr[0];
                if (my0Var != null) {
                    my0Var.dismiss();
                    my0VarArr[0] = null;
                }
                hm.d3(new ai3(bl3Var, (byte) 27), 300L);
                break;
            case 4:
                bl3 bl3Var2 = (bl3) this.b;
                bl3Var2.getMessagesController().c((ArrayList) this.c, (bl3Var2.Y2 == 0 && bl3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                jj3 jj3Var = (jj3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                bl3 bl3Var3 = jj3Var.a;
                bl3Var3.J2 = null;
                mha mhaVar = bl3Var3.I2;
                if (mhaVar != null && mhaVar.h) {
                    mhaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                xj3 xj3Var = (xj3) this.b;
                e[] eVarArr = (e[]) this.c;
                xj3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                rk3 rk3Var = (rk3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                bl3 bl3Var4 = rk3Var.b;
                boolean z = bl3Var4.I4(bl3Var4.f0[0]) && !bl3Var4.U1;
                bl3Var4.U4(true, true);
                bl3Var4.I2();
                if (z && bl3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = bl3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) bl3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && bl3Var4.H4(bl3Var4.f0[0], dialog)) {
                            bl3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        bl3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (bl3Var4.getMessagesController().w2(j2) || bl3Var4.getMessagesController().D2(j2)) {
                        ye7 messagesController = bl3Var4.getMessagesController();
                        nh7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new ag2((Object) messagesStorage, j, (Object) new cc7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    bl3Var4.getMessagesController().x3(j, 0L);
                    int i3 = dialog2.top_message;
                    bl3Var4.getMessagesController().s3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((rk3) this.b).c((ee7) this.c);
                break;
            case 9:
                sl3 sl3Var = (sl3) this.b;
                TLObject tLObject = (TLObject) this.c;
                ol3 ol3Var = sl3Var.b;
                ArrayList arrayList2 = sl3Var.h;
                int i4 = sl3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ye7.t1(i4).k4(popularappbots.users, false);
                    nh7.a0(i4).n1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    sl3Var.g = str;
                    sl3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    sl3Var.f = currentTimeMillis;
                    if (!sl3Var.i) {
                        sl3Var.i = true;
                        String str2 = sl3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = m2f.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        nh7 a0 = nh7.a0(i4);
                        a0.a.c(new ic7((Object) sl3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    sl3Var.c = false;
                    ol3Var.run();
                    break;
                } else {
                    sl3Var.g = null;
                    sl3Var.e = true;
                    sl3Var.c = false;
                    ol3Var.run();
                    break;
                }
            case 10:
                an3 an3Var = (an3) this.b;
                View view = (View) this.c;
                an3Var.n0 = false;
                an3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                a0a a0aVar = (a0a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = a0aVar.t0;
                ArrayList arrayList4 = a0aVar.L;
                a0aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        a0aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ye7.t1(i6).k4(tL_contacts_sponsoredPeers.users, true);
                    ye7.t1(i6).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    a0aVar.f();
                    break;
                }
                break;
            case 12:
                a0a a0aVar2 = (a0a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                a0aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    nh7.a0(a0aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 13:
                ((gn3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((in3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                tn3 tn3Var = (tn3) this.c;
                un3[] un3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    tn3Var.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                hab habVar = (hab) this.c;
                un3[] un3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    habVar.a(null, null, true);
                    break;
                }
                break;
            case 17:
                zn3 zn3Var = (zn3) this.b;
                ep3 ep3Var = (ep3) this.c;
                byte[] bArr = new byte[3200];
                while (!zn3Var.d) {
                    int read = zn3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            Log.d("Dictation", "audio read " + read);
                            break;
                        }
                    } else {
                        zn3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        ep3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((io3) this.b).c((jn3) this.c);
                break;
            case 19:
                io3 io3Var = (io3) this.b;
                jp3 jp3Var = (jp3) this.c;
                if (io3Var.G == jp3Var && io3Var.r == 1) {
                    jp3Var.l();
                    break;
                }
                break;
            case 20:
                ((zf2) this.b).a((jn3) this.c);
                break;
            case 21:
                hm.c3(new om3(this.c, DictationLid.k((byte[]) this.b).length / 32, (byte) 2));
                break;
            case 22:
                jp3 jp3Var2 = (jp3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!jp3Var2.h) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                cq3 cq3Var = (cq3) this.b;
                bq3 bq3Var = (bq3) this.c;
                cq3Var.g--;
                SparseIntArray sparseIntArray = cq3Var.b;
                int i10 = sparseIntArray.get(bq3Var.index) - 1;
                int i11 = bq3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    cq3Var.c.remove(bq3Var);
                    cq3Var.a.add(bq3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                tu3 tu3Var = (tu3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(hm.L(26.0f), hm.L(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                hm.c3(new ye3(tu3Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((tu3) this.b).setImage((Bitmap) this.c);
                break;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.F1;
                editTextBoldCursor.p0.draw(canvas2);
                break;
            case 27:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 28:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            default:
                yw3 yw3Var = (yw3) this.b;
                s67 s67Var = (s67) this.c;
                zv1 zv1Var = yw3Var.a;
                p7b p7bVar = new p7b(zv1Var.getParentActivity(), yw3Var.a, s67.j1(s67Var.k), null, zv1Var.a0, zv1Var.getResourceProvider());
                boolean Y7 = zv1Var.Y7();
                p7bVar.i0 = Y7;
                p7bVar.n = Y7;
                zv1Var.showDialog(p7bVar);
                break;
        }
    }
}
