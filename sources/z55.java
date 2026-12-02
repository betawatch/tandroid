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
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z55 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z55(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02df  */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        boolean z;
        AnimatorSet animatorSet;
        ArrayList arrayList;
        int i;
        so6 a;
        byte b = this.a;
        float f = 1.0f;
        byte b2 = 4;
        byte b3 = 1;
        int i2 = 0;
        Object[] objArr = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e65 e65Var = (e65) obj3;
                e65Var.k = false;
                or7.f(e65Var.a).k(256, new Object[0]);
                ((d0d) obj2).a((String) obj);
                break;
            case 1:
                ((r55) obj3).close();
                ((z55) obj2).a((String) obj);
                break;
            case 2:
                gl.d3(new tg4(obj3, obj2, obj, (byte) 13));
                break;
            case 3:
                ((x75) obj3).h = false;
                ((d75) obj2).a(null, (String) obj);
                break;
            case 4:
                ((r55) obj3).close();
                ((et) obj2).a((String) obj);
                break;
            case 5:
                ((r55) obj3).close();
                ((et) obj2).a((String) obj);
                break;
            case 6:
                wb5 wb5Var = (wb5) obj3;
                ((sb) obj2).setVisibility(0);
                wb5Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                wb5Var.d = paint;
                Bitmap bitmap = wb5Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                wb5Var.e = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, etb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, etb.I.o() ? -0.02f : -0.04f);
                wb5Var.d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                break;
            case 7:
                i96 i96Var = (i96) obj3;
                TLRPC.User[] userArr = (TLRPC.User[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                i96Var.c();
                if (user != null) {
                    long j = userArr[0].id;
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    i96Var.u(new h96(bundle, user, userArr, j), false);
                    break;
                }
                break;
            case 8:
                zi8 zi8Var = (zi8) obj3;
                id6 id6Var = (id6) obj2;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                if (zi8Var != null) {
                    zi8Var.a();
                }
                if (id6Var != null) {
                    id6Var.c(surfaceTexture);
                    break;
                } else if (surfaceTexture != null) {
                    surfaceTexture.release();
                    break;
                }
                break;
            case 9:
                bm7 bm7Var = (bm7) obj3;
                String str = (String) obj2;
                List<TLRPC.User> list = (List) obj;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = bm7Var.W1;
                arrayList2.clear();
                if (list != null) {
                    for (TLRPC.User user2 : list) {
                        if (user2 != null && !hashSet.contains(Long.valueOf(user2.id)) && bm7Var.T0(user2)) {
                            arrayList2.add(user2);
                            hashSet.add(Long.valueOf(user2.id));
                        }
                    }
                }
                Boolean bool = bm7Var.i2;
                if (bool == null || !bool.booleanValue()) {
                    bm7Var.W0(true, true);
                    break;
                } else {
                    z55 z55Var = new z55(bm7Var, hashSet, (byte) 10);
                    fg7 s1 = fg7.s1(dgc.t0);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(dgc.t0);
                    if (str == null || str.isEmpty()) {
                        gl.d3(new rz(z55Var, (byte) 19));
                    } else {
                        TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                        tL_contacts_search.q = str;
                        tL_contacts_search.limit = 50;
                        i2 = connectionsManager.sendRequest(tL_contacts_search, new pl(s1, z55Var, (byte) 3));
                    }
                    bm7Var.d2 = i2;
                    break;
                }
                break;
            case 10:
                bm7 bm7Var2 = (bm7) obj3;
                HashSet hashSet2 = (HashSet) obj2;
                List<TLRPC.User> list2 = (List) obj;
                if (list2 != null) {
                    for (TLRPC.User user3 : list2) {
                        if (user3 != null && !hashSet2.contains(Long.valueOf(user3.id)) && bm7Var2.T0(user3)) {
                            bm7Var2.W1.add(user3);
                            hashSet2.add(Long.valueOf(user3.id));
                        }
                    }
                }
                bm7Var2.W0(true, true);
                break;
            case 11:
                ep7 ep7Var = (ep7) obj3;
                String str2 = (String) obj2;
                TLRPC.User user4 = (TLRPC.User) obj;
                if (user4 == null) {
                    ep7Var.G1.setImageDrawable(null);
                    ep7Var.p1.setText(gl.F2(gl.O2(ue6.M0(2131748021, null), -1, 0, new cp7(ep7Var, str2, objArr == true ? 1 : 0), null), true, gl.M(2.6666667f), gl.M(1.0f)));
                } else {
                    Drawable mutate = ep7Var.getContext().getResources().getDrawable(R.drawable.msg_text_check).mutate();
                    cub.x(ep7Var.G1, mutate, etb.v6, ep7Var.H0, PorterDuff.Mode.SRC_IN);
                    ep7Var.G1.setImageDrawable(mutate);
                    boolean z2 = user4.contact;
                    t96 t96Var = ep7Var.p1;
                    if (z2) {
                        t96Var.setText(gl.F2(gl.O2(ue6.M0(2131748022, null), -1, 0, new cp7(ep7Var, user4, b3), null), true, gl.M(2.6666667f), gl.M(1.0f)));
                    } else {
                        t96Var.setText(ue6.M0(2131748020, null));
                    }
                }
                ep7Var.D0(false);
                break;
            case 12:
                ArrayList arrayList3 = (ArrayList) obj3;
                ne0[] ne0VarArr = (ne0[]) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        String str3 = (String) arrayList3.get(i3);
                        int i4 = 0;
                        while (true) {
                            if (i4 < tL_messages_stickerSet.packs.size()) {
                                if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon, str3)) {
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
                            ne0VarArr[i3].k(iq5.b(document), "40_40", iq5.c(ud4.x(document.thumbs, 40, false, null, false), document), "40_40", yw3.f(str3), null);
                        }
                    }
                    break;
                }
                break;
            case 13:
                ((String[]) obj3)[0] = (String) obj;
                ((av7) obj2).run();
                break;
            case 14:
                qx7.v((TL_stars.TL_starGiftUnique) obj3, ue6.a0(null, null, ((Boolean) obj).booleanValue() ? 2131749463 : 2131749573, (String) obj2));
                break;
            case 15:
                ((dy7) obj3).g0((View) obj2, (String) obj);
                break;
            case 16:
                zfb zfbVar = (zfb) obj3;
                ugb ugbVar = (ugb) obj2;
                int max = Math.max(0, Math.max(((Integer) obj).intValue() - ugbVar.getBottomPadding2(), zfbVar.n2 - ugbVar.getPaddingUnderContainer()));
                zfbVar.R();
                if (max > 0) {
                    o54 o54Var = zfbVar.z0;
                    if ((o54Var instanceof xqb) && ((xqb) o54Var).getEditText().isFocused()) {
                        z = true;
                        animatorSet = zfbVar.D1;
                        if (animatorSet != null) {
                            animatorSet.cancel();
                        }
                        zfbVar.D1 = new AnimatorSet();
                        arrayList = new ArrayList();
                        p18 p18Var = zfbVar.T0;
                        Property property = View.TRANSLATION_Y;
                        arrayList.add(ObjectAnimator.ofFloat(p18Var, (Property<p18, Float>) property, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - gl.M(8.0f)) : 0.0f));
                        arrayList.add(ObjectAnimator.ofFloat(zfbVar.J0, (Property<i18, Float>) property, max <= 0 ? Math.min(0, gl.M(40.0f) + (-max)) : 0));
                        f7 f7Var = zfbVar.M0;
                        Property property2 = View.ALPHA;
                        arrayList.add(ObjectAnimator.ofFloat(f7Var, (Property<f7, Float>) property2, !z ? 0.0f : 1.0f));
                        arrayList.add(ObjectAnimator.ofFloat(zfbVar.r0, (Property<qz7, Float>) property2, (z || zfbVar.r1) ? 1.0f : 0.0f));
                        lz7 lz7Var = zfbVar.q0;
                        if (z && !zfbVar.r1) {
                            f = 0.0f;
                        }
                        arrayList.add(ObjectAnimator.ofFloat(lz7Var, (Property<lz7, Float>) property2, f));
                        zfbVar.S0();
                        zfbVar.D1.playTogether(arrayList);
                        AnimatorSet animatorSet2 = zfbVar.D1;
                        if (z) {
                            animatorSet2.setDuration(350L);
                            zfbVar.D1.setInterpolator(q53.h);
                        } else {
                            animatorSet2.setDuration(250L);
                            zfbVar.D1.setInterpolator(gb.w);
                        }
                        zfbVar.D1.start();
                        for (i = 0; i < arrayList.size(); i++) {
                            ((Animator) arrayList.get(i)).setDuration(z ? 350L : 250L);
                            ((Animator) arrayList.get(i)).setInterpolator(z ? q53.h : gb.w);
                            ((Animator) arrayList.get(i)).start();
                        }
                        if (!z) {
                            zfbVar.O0(false);
                        }
                        if (zfbVar.X1 != z) {
                            zfbVar.c0();
                        }
                        zfbVar.X1 = z;
                        break;
                    }
                }
                z = false;
                animatorSet = zfbVar.D1;
                if (animatorSet != null) {
                }
                zfbVar.D1 = new AnimatorSet();
                arrayList = new ArrayList();
                p18 p18Var2 = zfbVar.T0;
                Property property3 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(p18Var2, (Property<p18, Float>) property3, max <= 0 ? Math.min(0.0f, ((-max) / 2.0f) - gl.M(8.0f)) : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(zfbVar.J0, (Property<i18, Float>) property3, max <= 0 ? Math.min(0, gl.M(40.0f) + (-max)) : 0));
                f7 f7Var2 = zfbVar.M0;
                Property property22 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f7Var2, (Property<f7, Float>) property22, !z ? 0.0f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(zfbVar.r0, (Property<qz7, Float>) property22, (z || zfbVar.r1) ? 1.0f : 0.0f));
                lz7 lz7Var2 = zfbVar.q0;
                if (z) {
                    f = 0.0f;
                }
                arrayList.add(ObjectAnimator.ofFloat(lz7Var2, (Property<lz7, Float>) property22, f));
                zfbVar.S0();
                zfbVar.D1.playTogether(arrayList);
                AnimatorSet animatorSet22 = zfbVar.D1;
                if (z) {
                }
                zfbVar.D1.start();
                while (i < arrayList.size()) {
                }
                if (!z) {
                }
                if (zfbVar.X1 != z) {
                }
                zfbVar.X1 = z;
                break;
            case 17:
                m18 m18Var = (m18) obj3;
                b18 b18Var = (b18) obj2;
                k2d k2dVar = (k2d) obj;
                if (k2dVar != null) {
                    b18Var.dismiss();
                    m18Var.y0(false);
                    m18Var.a0(m18Var.m0(k2dVar));
                    break;
                }
                break;
            case 18:
                m18 m18Var2 = (m18) obj3;
                w96 w96Var = (w96) obj2;
                k96 k96Var = (k96) obj;
                if (w96Var != null) {
                    int i6 = m18Var2.v1;
                    w96Var.w0 = k96Var;
                    w96Var.s0.b(i6, k96Var, false);
                    w96Var.m();
                    m18Var2.a0(w96Var);
                    break;
                } else {
                    m18Var2.a0(m18Var2.f0(k96Var));
                    break;
                }
            case 19:
                ya8 ya8Var = (ya8) obj3;
                kh1 kh1Var = (kh1) obj;
                ya8Var.z3 = kh1Var;
                o76.i1(new cv0(ya8Var, (byte) 9), (TL_stories.TL_premium_boostsStatus) obj2, kh1Var, ya8Var.r1, true);
                ohb ohbVar = ya8Var.z0;
                if (ohbVar != null) {
                    ohbVar.k1 = false;
                    ohbVar.U();
                    break;
                }
                break;
            case 20:
                an8 an8Var = (an8) obj3;
                e eVar = (e) obj2;
                Long l = (Long) obj;
                Bundle bundle2 = new Bundle();
                if (l.longValue() >= 0) {
                    bundle2.putLong("user_id", l.longValue());
                } else {
                    bundle2.putLong("chat_id", -l.longValue());
                }
                eVar.presentFragment(new ProfileActivity(bundle2, null));
                an8Var.b(false);
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj2;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) obj;
                RectF rectF = ProfileActivity.Z6;
                TL_account.updateBirthday updatebirthday = new TL_account.updateBirthday();
                updatebirthday.flags |= 1;
                updatebirthday.birthday = tL_birthday;
                TL_account.TL_birthday tL_birthday2 = userFull.birthday;
                userFull.flags2 |= 32;
                userFull.birthday = tL_birthday;
                profileActivity.getMessagesController().j2();
                profileActivity.getConnectionsManager().sendRequest(updatebirthday, new es8(profileActivity, userFull, tL_birthday2, b2), 1024);
                break;
            case 22:
                ProfileActivity profileActivity2 = (ProfileActivity) obj3;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity2.getClass();
                ((hd) obj2).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    vgb D = vgb.D(profileActivity2.getParentActivity(), profileActivity2.getCurrentAccount());
                    long a2 = profileActivity2.a();
                    D.O = a2;
                    lgb lgbVar = D.d1;
                    if (lgbVar != null) {
                        lgbVar.setDialogId(a2);
                    }
                    D.R(null);
                    break;
                }
                break;
            case 23:
                dx8 dx8Var = (dx8) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                TLRPC.Document j2 = i6a.j(tL_messages_stickerSet2, str4);
                if (j2 == null) {
                    StringBuilder p = zo8.p("couldn't find ", str4, " sticker in EmojiAnimations");
                    String[] strArr = gx8.s;
                    zd4.d(p.toString());
                    break;
                } else {
                    fx8 fx8Var = new fx8(null);
                    dx8Var.c = fx8Var;
                    dx8Var.e.add(fx8Var);
                    int f2 = dx3.f();
                    dx8Var.c.M(0);
                    fx8 fx8Var2 = dx8Var.c;
                    String str5 = f2 + "_" + f2 + "_precache";
                    bj8 bj8Var = new bj8(dx8Var, (byte) 17);
                    fx8Var2.getClass();
                    fx8Var2.h1 = new ex8(new Runnable[]{bj8Var});
                    fx8Var2.d0(iq5.b(j2), str5, null, null, tL_messages_stickerSet2, 0);
                    dx8Var.c.I();
                    dx8Var.g[1] = true;
                    dx8Var.a();
                    break;
                }
            case 24:
                cla claVar = (cla) obj3;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
                String str6 = (String) obj;
                z1b z1bVar = claVar.e;
                int i7 = tL_starGiftCollection.collection_id;
                z1bVar.getClass();
                TL_stars.updateStarGiftCollection updatestargiftcollection = new TL_stars.updateStarGiftCollection();
                int i8 = z1bVar.a;
                updatestargiftcollection.peer = fg7.s1(i8).j1(z1bVar.b);
                updatestargiftcollection.collection_id = i7;
                updatestargiftcollection.flags |= 1;
                updatestargiftcollection.title = str6;
                ConnectionsManager.getInstance(i8).sendRequest(updatestargiftcollection, null);
                tL_starGiftCollection.title = str6;
                claVar.f(true);
                break;
            case 25:
                z49 z49Var = (z49) obj3;
                w49 w49Var = (w49) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (!w49Var.G && w49Var.e == null) {
                    z49Var.E0(w49Var, bitmap2);
                    break;
                }
                break;
            case 26:
                ((mm0) obj3).a((HashSet) obj2);
                break;
            case 27:
                xk9 xk9Var = (xk9) obj3;
                Object obj4 = (so6) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7)) {
                    Editable text = xk9Var.getText();
                    int spanStart = text.getSpanStart(obj4);
                    int spanEnd = text.getSpanEnd(obj4);
                    if (spanStart >= 0 && spanEnd >= 0 && (a = so6.a(str7, xk9Var.getCurrentTextColor(), gl.M(wja.S0 + 4))) != null) {
                        boolean z3 = xk9Var.n2;
                        if (z3) {
                            xk9Var.setLocked(false);
                        }
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        int max2 = Math.max(0, Math.min(spanStart, xk9Var.length()));
                        text.replace(max2, Math.max(max2, Math.min(spanEnd, xk9Var.length())), spannableString);
                        xk9Var.setSelection(Math.min(max2 + 1, xk9Var.length()));
                        if (z3) {
                            xk9Var.setLocked(true);
                            break;
                        }
                    }
                }
                break;
            case 28:
                rl9 rl9Var = (rl9) obj3;
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) obj2;
                String str8 = (String) obj;
                if (pageblockmath != null) {
                    pageblockmath.source = str8;
                    rl9Var.Q.g3.O(false);
                    break;
                } else {
                    TL_iv.pageBlockMath pageblockmath2 = new TL_iv.pageBlockMath();
                    pageblockmath2.source = str8;
                    rl9Var.Q.T1(pageblockmath2);
                    break;
                }
            default:
                in9 in9Var = (in9) obj3;
                TL_iv.pageBlockMath pageblockmath3 = (TL_iv.pageBlockMath) obj2;
                String str9 = (String) obj;
                in9Var.getClass();
                if (!TextUtils.equals(str9, pageblockmath3.source)) {
                    vl9 vl9Var = in9Var.R3;
                    if (vl9Var != null) {
                        vl9Var.d();
                    }
                    pageblockmath3.source = str9;
                    in9Var.g3.O(false);
                    vl9 vl9Var2 = in9Var.R3;
                    if (vl9Var2 != null) {
                        vl9Var2.h();
                    }
                    in9Var.p3.onContentChanged();
                    break;
                }
                break;
        }
    }
}
