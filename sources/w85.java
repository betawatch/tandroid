// default package

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_updateBirthday;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_payments_updateStarGiftCollection;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w85 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w85(c cVar, g95 g95Var, d7d d7dVar) {
        this.a = (byte) 0;
        this.b = g95Var;
        this.c = d7dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02d1  */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 13;
        float f = 1.0f;
        byte b4 = 9;
        int i2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                g95 g95Var = (g95) obj3;
                d7d d7dVar = (d7d) obj2;
                String str = (String) obj;
                if (str != null) {
                    g95Var.close();
                    c.o("prepare disable backup, failed to save secret phrase to local storage: ".concat(str));
                    d7dVar.a(null, str);
                    break;
                } else {
                    c.V("prepare disable backup: done!");
                    d7dVar.a(g95Var, null);
                    break;
                }
            case 1:
                c cVar = (c) obj3;
                e7d e7dVar = (e7d) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    c.o("disableBackupWithoutUpdatingPhrase: ".concat(str2));
                    e7dVar.a(str2);
                    break;
                } else {
                    c.V("sending disableBackup to server");
                    qb8.a(cVar.a, new vb((byte) 6), null, null, null, new xp0(cVar, e7dVar, b2), true, true, new b64((mn4) null, (m85) null));
                    break;
                }
            case 2:
                u95 u95Var = (u95) obj3;
                u95Var.l = false;
                xw7.f(u95Var.a).k(xw7.j4, new Object[0]);
                ((r8d) obj2).a((String) obj);
                break;
            case 3:
                ((j95) obj3).close();
                ((w85) obj2).a((String) obj);
                break;
            case 4:
                bm.g3(new ui4((kb5) obj3, (zh3) obj2, (String) obj, b3));
                break;
            case 5:
                ((pb5) obj3).h = false;
                ((ua5) obj2).a(null, (String) obj);
                break;
            case 6:
                ((j95) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 7:
                ((j95) obj3).close();
                ((rd) obj2).a((String) obj);
                break;
            case 8:
                wf5 wf5Var = (wf5) obj3;
                ((wb) obj2).setVisibility(0);
                wf5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                wf5Var.d = paint;
                Bitmap bitmap = wf5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                wf5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, p0c.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, p0c.I.o() ? -0.02f : -0.04f);
                wf5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                ho9 ho9Var = (ho9) obj;
                String str3 = LaunchActivity.G1;
                launchActivity.v1 = null;
                ho9Var.Z((Uri) obj2);
                launchActivity.u0(ho9Var);
                break;
            case 10:
                jd6 jd6Var = (jd6) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                jd6Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    jd6Var.v(new id6(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 11:
                xo8 xo8Var = (xo8) obj3;
                kh6 kh6Var = (kh6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (xo8Var != null) {
                    xo8Var.a();
                }
                if (kh6Var != null) {
                    kh6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 12:
                gq7 gq7Var = (gq7) obj3;
                String str4 = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = gq7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && gq7Var.U0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = gq7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    gq7Var.X0(true, true);
                    break;
                } else {
                    w85 w85Var = new w85(gq7Var, hashSet, b3);
                    pk7 u1 = pk7.u1(znc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
                    if (str4 == null || str4.isEmpty()) {
                        bm.g3(new vz(w85Var, (byte) 20));
                    } else {
                        TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                        tLMethod_contacts_search.q = str4;
                        tLMethod_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tLMethod_contacts_search, new km(u1, w85Var, b2));
                    }
                    gq7Var.d2 = i2;
                    break;
                }
                break;
            case 13:
                gq7 gq7Var2 = (gq7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && gq7Var2.U0(user3)) {
                            gq7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                gq7Var2.X0(true, true);
                break;
            case 14:
                jt7 jt7Var = (jt7) obj3;
                String str5 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    jt7Var.G1.setImageDrawable(null);
                    jt7Var.p1.setText(bm.I2(bm.R2(wi6.M0(2131747940, null), -1, 0, new im7(jt7Var, str5, (byte) 8), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                } else {
                    Drawable mutate = jt7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    r1c.x(jt7Var.G1, mutate, p0c.p6, jt7Var.H0, PorterDuff.Mode.SRC_IN);
                    jt7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    ud6 ud6Var = jt7Var.p1;
                    if (z2) {
                        ud6Var.setText(bm.I2(bm.R2(wi6.M0(2131747941, null), -1, 0, new im7(jt7Var, user4, b4), null), true, bm.M(2.6666667f), bm.M(1.0f)));
                    } else {
                        ud6Var.setText(wi6.M0(2131747939, null));
                    }
                }
                jt7Var.E0(false);
                break;
            case 15:
                su7 su7Var = (su7) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                ((im7) obj2).run();
                if (tL_error != null && "HIDDEN_CHANNELS_LIMIT".equals(tL_error.text) && !su7Var.h) {
                    xu2.u(null, 2131747899, j41.b0(su7Var), R.raw.error, 36);
                    break;
                }
                break;
            case 16:
                ArrayList arrayList3 = (ArrayList) obj3;
                mf0[] mf0VarArr = (mf0[]) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str6 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < tL_messages_stickerSet.packs.size()) {
                                if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon, str6)) {
                                    i4++;
                                } else {
                                    long longValue = tL_messages_stickerSet.packs.get(i4).documents.get(0).longValue();
                                    for (int i5 = 0; i5 < tL_messages_stickerSet.documents.size(); i5++) {
                                        if (tL_messages_stickerSet.documents.get(i5).id == longValue) {
                                            document = tL_messages_stickerSet.documents.get(i5);
                                        }
                                    }
                                }
                            }
                        }
                        document = null;
                        if (document != null) {
                            mf0VarArr[i3].k(gu5.b(document), "40_40", gu5.c(uf4.y(document.thumbs, 40, false, null, false), document), "40_40", sy3.f(str6), null);
                        }
                    }
                    break;
                }
                break;
            case 17:
                ((String[]) obj3)[0] = (String) obj;
                ((f08) obj2).run();
                break;
            case 18:
                l38.x((TL_stars.TL_starGiftUnique) obj3, wi6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749401 : 2131749514, (String) obj2), null);
                break;
            case 19:
                ((y38) obj3).g0((View) obj2, (String) obj);
                break;
            case 20:
                bnb bnbVar = (bnb) obj3;
                wnb wnbVar = (wnb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - wnbVar.getBottomPadding2(), bnbVar.a2 - wnbVar.getPaddingUnderContainer()));
                bnbVar.K();
                if (max > 0) {
                    e74 e74Var = bnbVar.k0;
                    if ((e74Var instanceof hyb) && ((hyb) e74Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = bnbVar.q1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        bnbVar.q1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        o78 o78Var = bnbVar.E0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(o78Var, (Property<o78, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(bnbVar.u0, (Property<t68, Float>) property, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                        h7 h7Var = bnbVar.x0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(h7Var, (Property<h7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(bnbVar.c0, (Property<m58, Float>) property2, (z || bnbVar.e1) ? 1.0f : 0.0f));
                        h58 h58Var = bnbVar.b0;
                        if (z && !bnbVar.e1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(h58Var, (Property<h58, Float>) property2, f));
                        bnbVar.N0();
                        bnbVar.q1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = bnbVar.q1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            bnbVar.q1.setInterpolator(a73.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            bnbVar.q1.setInterpolator(kb.w);
                        }
                        bnbVar.q1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? a73.h : kb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            bnbVar.J0(false);
                        }
                        if (bnbVar.K1 != z) {
                            bnbVar.W();
                        }
                        bnbVar.K1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = bnbVar.q1;
                if (animatorSet != null) {
                }
                bnbVar.q1 = new AnimatorSet();
                arrayList = new ArrayList();
                o78 o78Var2 = bnbVar.E0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(o78Var2, (Property<o78, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - bm.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(bnbVar.u0, (Property<t68, Float>) property3, max <= 0 ? Math.min(0, bm.M(40.0f) + (-max)) : 0));
                h7 h7Var2 = bnbVar.x0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(h7Var2, (Property<h7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(bnbVar.c0, (Property<m58, Float>) property22, (z || bnbVar.e1) ? 1.0f : 0.0f));
                h58 h58Var2 = bnbVar.b0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(h58Var2, (Property<h58, Float>) property22, f));
                bnbVar.N0();
                bnbVar.q1.playTogether(arrayList);
                AnimatorSet animatorSet22 = bnbVar.q1;
                if (z) {
                }
                bnbVar.q1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (bnbVar.K1 != z) {
                }
                bnbVar.K1 = z;
                break;
            case 21:
                l78 l78Var = (l78) obj3;
                a78 a78Var = (a78) obj2;
                fbd fbdVar = (fbd) obj;
                if (fbdVar != null) {
                    a78Var.dismiss();
                    l78Var.s0(false);
                    l78Var.U(l78Var.g0(fbdVar));
                    break;
                }
                break;
            case 22:
                l78 l78Var2 = (l78) obj3;
                xd6 xd6Var = (xd6) obj2;
                ld6 ld6Var = (ld6) obj;
                if (xd6Var != null) {
                    int i6 = l78Var2.i1;
                    xd6Var.w0 = ld6Var;
                    xd6Var.s0.b(i6, ld6Var, false);
                    xd6Var.m();
                    l78Var2.U(xd6Var);
                    break;
                } else {
                    l78Var2.U(l78Var2.Z(ld6Var));
                    break;
                }
            case 23:
                vg8 vg8Var = (vg8) obj3;
                fi1 fi1Var = (fi1) obj;
                vg8Var.k3 = fi1Var;
                qb6.j1(new vv0(vg8Var, b4), (TL_stories.TL_premium_boostsStatus) obj2, fi1Var, vg8Var.c1, true);
                qob qobVar = vg8Var.k0;
                if (qobVar != null) {
                    qobVar.k1 = false;
                    qobVar.U();
                    break;
                }
                break;
            case 24:
                ws8 ws8Var = (ws8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                ws8Var.b(false);
                break;
            case 25:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.g7;
                TLMethod_account_updateBirthday tLMethod_account_updateBirthday = new TLMethod_account_updateBirthday();
                tLMethod_account_updateBirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().l2();
                profileActivity.getConnectionsManager().sendRequest(tLMethod_account_updateBirthday, new lc8((Object) profileActivity, (Object) userFull, (Object) tL_birthday2, (byte) 7), 1024);
                break;
            case 26:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.g7;
                profileActivity2.getClass();
                ((de) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xnb D = xnb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a = profileActivity2.a();
                    D.O = a;
                    onb onbVar = D.d1;
                    if (onbVar != null) {
                        onbVar.setDialogId(a);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 27:
                d39 d39Var = (d39) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document i7 = jca.i(tL_messages_stickerSet2, str7);
                if (i7 == null) {
                    StringBuilder p = vu8.p("couldn't find ", str7, " sticker in EmojiAnimations");
                    String[] strArr = g39.s;
                    zf4.d(p.toString());
                    break;
                } else {
                    f39 f39Var = new f39(null);
                    d39Var.c = f39Var;
                    d39Var.e.add(f39Var);
                    int f2 = wy3.f();
                    d39Var.c.L(0);
                    f39 f39Var2 = d39Var.c;
                    String str8 = f2 + "_" + f2 + "_precache";
                    zm8 zm8Var = new zm8(d39Var, (byte) 25);
                    f39Var2.getClass();
                    f39Var2.h1 = new e39(new Runnable[]{zm8Var});
                    f39Var2.b0(gu5.b(i7), str8, null, null, tL_messages_stickerSet2, 0);
                    d39Var.c.H();
                    d39Var.g[1] = true;
                    d39Var.a();
                    break;
                }
            case 28:
                mra mraVar = (mra) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str9 = (String) obj;
                q8b q8bVar = mraVar.e;
                int i8 = tL_starGiftCollection.collection_id;
                q8bVar.getClass();
                TLMethod_payments_updateStarGiftCollection tLMethod_payments_updateStarGiftCollection = new TLMethod_payments_updateStarGiftCollection();
                int i9 = q8bVar.a;
                tLMethod_payments_updateStarGiftCollection.peer = pk7.u1(i9).l1(q8bVar.b);
                tLMethod_payments_updateStarGiftCollection.collection_id = i8;
                tLMethod_payments_updateStarGiftCollection.title = str9;
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod_payments_updateStarGiftCollection, null);
                tL_starGiftCollection.title = str9;
                mraVar.f(true);
                break;
            default:
                hb9 hb9Var = (hb9) obj3;
                eb9 eb9Var = (eb9) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!eb9Var.G && eb9Var.e == null) {
                    hb9Var.E0(eb9Var, bitmap2);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ w85(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
