// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ze8 extends i9 {
    public boolean c;
    public final /* synthetic */ s83 d;
    public final /* synthetic */ nmb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ cf8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ ef8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze8(ef8 ef8Var, Context context, s83 s83Var, s83 s83Var2, nmb nmbVar, boolean z, boolean z2, boolean z3, Context context2, cf8 cf8Var, boolean[] zArr) {
        super(context, s83Var, true);
        this.x = ef8Var;
        this.d = s83Var2;
        this.e = nmbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = cf8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:260:0x0152, code lost:
    
        if (r15.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0140, code lost:
    
        if (r8.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0154, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0926, code lost:
    
        if (r2.bot_can_edit != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0951, code lost:
    
        if (r2.delete_stories != false) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x095b, code lost:
    
        if (r0.delete_stories != false) goto L341;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:246:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0436  */
    /* JADX WARN: Type inference failed for: r1v167, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r26v2 */
    @Override // i9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        TL_stories.StoryItem storyItem;
        s83 s83Var;
        Context context;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        nmb nmbVar;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        s83 s83Var2;
        s83 s83Var3;
        final nmb nmbVar2;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final ze8 ze8Var;
        s83 s83Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        s83 s83Var5;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        String str2;
        pg6 pg6Var;
        TLRPC.GroupCall groupCall;
        pg6 pg6Var2;
        String str3;
        String M02;
        int i2;
        String str4;
        int i3;
        byte b2;
        ?? r26;
        dib dibVar;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet j1;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.InputStickerSet j12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        final ze8 ze8Var2;
        nmb nmbVar3;
        byte b3;
        s83 s83Var6;
        final nmb nmbVar4;
        int i4;
        nmb nmbVar5;
        int i5;
        int i6;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        Context context2;
        nmb nmbVar6;
        TL_stories.StoryItem storyItem4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str5;
        int i7;
        TLRPC.User user2;
        boolean z;
        long j;
        TLRPC.Chat chat2;
        boolean z2;
        boolean z3;
        ef8 ef8Var = this.x;
        s83 s83Var7 = ef8Var.c0;
        df8 df8Var = ef8Var.p1;
        boolean z4 = this.h;
        Context context3 = this.r;
        nmb nmbVar7 = this.e;
        s83 s83Var8 = this.d;
        if (z4 || df8Var.b != null) {
            TL_stories.StoryItem storyItem5 = df8Var.a;
            if (df8Var.b != null) {
                context = context3;
                storyItem = storyItem5;
                s83Var = s83Var8;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, hi6.M0(2131752564, null), false, s83Var8).setOnClickListener(new ue8(this, (byte) 0));
            } else {
                storyItem = storyItem5;
                s83Var = s83Var8;
                context = context3;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if (!(ef8Var.d1 || ef8Var.t1.g(ef8Var.c1)) || df8Var.f || (storyItem2 = df8Var.a) == null) {
                nmbVar = nmbVar7;
            } else {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                s06 s06Var = new s06(actionBarPopupWindow$ActionBarPopupWindowLayout2, s83Var);
                s06Var.b(R.drawable.ic_ab_back, hi6.M0(2131753742, null), new wy2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                s06Var.k();
                nmbVar = nmbVar7;
                qfb A = ef8Var.getStoriesController().A(ef8Var.c1, true);
                qfb A2 = ef8Var.t1.A(ef8Var.c1, false);
                boolean z5 = A2 != null && A2.a();
                s83 s83Var9 = s83Var;
                s83Var = s83Var9;
                s06.e(s06Var, A, hashSet, z5, new ua8(this, s83Var, storyItem2, (byte) 5), new tv0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) s83Var9, (byte) 16));
                int b4 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(s06Var.I);
                c8 c8Var = new c8(0, s83Var, ef8Var.getContext(), false, false);
                ef8Var.f3 = c8Var;
                c8Var.k(hi6.M0(2131744365, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = ef8Var.f3;
                c8Var2.Q = new te8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b4, (byte) 1);
                c8Var2.setOnClickListener(new ue8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(ef8Var.f3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(cyb.B8, s83Var, ef8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, h3f.o(-1, 8));
            }
            byte b5 = 14;
            if (ef8Var.d1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i8 = ef8Var.d2;
                wjb wjbVar = isEmpty ? new wjb(3, i8, new ArrayList()) : new wjb(i8, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                s83Var2 = s83Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, hi6.M0(2131742335, null), false, s83Var2);
                c.setSubtext(wjbVar.toString());
                c.setOnClickListener(new tx4(this, wjbVar, storyItem, b5));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                s83Var2 = s83Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (ef8Var.d1 || this.f) {
                l8 l8Var2 = new l8(cyb.B8, s83Var2, ef8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, h3f.o(-1, 8));
            }
            if (!ef8Var.D2 && !df8Var.f && ((ef8Var.u0() || lj7.s1(ef8Var.d2).l5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, hi6.M0(ef8Var.u0() ? 2131751247 : 2131751179, null), false, s83Var2);
                ef8Var.T0 = c2;
                s83 s83Var10 = s83Var2;
                s83Var2 = s83Var10;
                c2.setOnClickListener(new hi(this, s83Var10, this.r, nmbVar, this.s, (byte) 13));
                if (ef8Var.t1.L(ef8Var.c1) && df8Var.e && !goa.b()) {
                    ef8Var.T0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem6 = df8Var.a;
            if (storyItem6 == null || !df8Var.e || df8Var.f || !(storyItem6.pinned || ef8Var.v0())) {
                s83Var3 = s83Var2;
                nmbVar2 = nmbVar;
            } else {
                s83Var3 = s83Var2;
                nmb nmbVar8 = nmbVar;
                nmbVar2 = nmbVar8;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, hi6.M0(2131744231, null), false, s83Var2).setOnClickListener(new hi(this, this.r, storyItem, nmbVar8, this.s, (byte) 14));
            }
            if ((ef8Var.d1 || (ef8Var.e1 && lj7.s1(ef8Var.d2).O1().g(storyItem.dialogId))) && !df8Var.f) {
                boolean z6 = storyItem.pinned;
                boolean z7 = !z6;
                if (ef8Var.d1) {
                    if (z6) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745549;
                        str = null;
                    }
                    M0 = hi6.M0(i, str);
                } else {
                    M0 = hi6.M0(!z6 ? 2131745550 : 2131745954, null);
                }
                s83 s83Var11 = s83Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z6 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, s83Var11);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                z93 z93Var = new z93(this, storyItem, z7, s83Var11, (byte) 5);
                ze8Var = this;
                s83Var4 = s83Var11;
                c3.setOnClickListener(z93Var);
            } else {
                ze8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                s83Var4 = s83Var3;
            }
            ze8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (ef8Var.D2 || df8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                s83Var5 = s83Var4;
            } else {
                if (df8Var.e) {
                    i3 = 2131745548;
                    str4 = null;
                } else {
                    str4 = null;
                    i3 = 2131745579;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                s83Var5 = s83Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, hi6.M0(i3, str4), false, s83Var5).setOnClickListener(new ue8(ze8Var, (byte) 11));
            }
            if (!lj7.s1(ef8Var.d2).N3() && !df8Var.f && !ef8Var.e1) {
                ef8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (ef8Var.e1 && ef8Var.v2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, hi6.M0(2131751721, null), false, s83Var5).setOnClickListener(new ue8(ze8Var, (byte) 12));
            }
            if (ef8Var.v2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, hi6.M0(2131752957, null), false, s83Var5).setOnClickListener(new ue8(ze8Var, (byte) 13));
            }
            TL_stories.StoryItem storyItem7 = df8Var.a;
            if (storyItem7 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem7.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (pg6Var2 = pg6.N) != null && pg6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    pg6 pg6Var3 = pg6.N;
                    boolean z8 = pg6Var3 != null && pg6Var3.r();
                    if (z8) {
                        str3 = null;
                        M02 = hi6.M0(2131743407, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str3 = null;
                        M02 = hi6.M0(2131748025, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, s83Var5).setOnClickListener(new x6((byte) 6, ze8Var, z8));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, hi6.M0(2131754747, str3), false, s83Var5).setOnClickListener(new ue8(ze8Var, b5));
                }
            }
            if (df8Var.f) {
                final byte b6 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, hi6.M0(2131746864, null), false, s83Var5).setOnClickListener(new View.OnClickListener(ze8Var) { // from class: ve8
                    public final /* synthetic */ ze8 b;

                    {
                        this.b = ze8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b7 = b6;
                        nmb nmbVar9 = nmbVar2;
                        ze8 ze8Var3 = this.b;
                        switch (b7) {
                            case 0:
                                ze8 ze8Var4 = ze8Var3.x.U0;
                                if (ze8Var4 != null) {
                                    ze8Var4.a();
                                }
                                nmbVar9.S();
                                break;
                            default:
                                ze8 ze8Var5 = ze8Var3.x.U0;
                                if (ze8Var5 != null) {
                                    ze8Var5.a();
                                }
                                nmbVar9.S();
                                break;
                        }
                    }
                });
            }
            if (df8Var.f && (ef8Var.c1 == dlc.h(ef8Var.d2).e() || bf2.w(14, lj7.s1(ef8Var.d2).M0(Long.valueOf(-ef8Var.c1))) || ((pg6Var = nmbVar2.B0) != null && df8Var.i(pg6Var.j()) && (groupCall = nmbVar2.B0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, hi6.M0(2131748508, null), false, s83Var5).setOnClickListener(new we8(ze8Var, s83Var5, nmbVar2, (byte) 0));
            }
            if (df8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, hi6.M0(2131748538, null), false, s83Var5);
                int i9 = cyb.k7;
                c4.i(0.12f, i9);
                c4.d(s83Var5.i(i9), s83Var5.i(i9));
                c4.setOnClickListener(new we8(ze8Var, s83Var5, nmbVar2, (byte) 1));
            }
            if (!df8Var.f) {
                if (!ef8Var.d1) {
                    bgb O1 = lj7.s1(ef8Var.d2).O1();
                    TL_stories.StoryItem storyItem8 = df8Var.a;
                    int i10 = O1.a;
                    if (storyItem8 != null) {
                        if (storyItem8.dialogId != dlc.h(i10).e()) {
                            if (storyItem8.dialogId > 0) {
                                TLRPC.User X1 = lj7.s1(i10).X1(Long.valueOf(storyItem8.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem8.dialogId < 0) {
                                TLRPC.Chat M04 = lj7.s1(i10).M0(Long.valueOf(-storyItem8.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z9 = storyItem8.out;
                                        if (z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z9) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights2 = M04.admin_rights;
                                            if (tL_chatAdminRights2 != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                str2 = null;
                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, hi6.M0(2131751557, null), false, s83Var5);
                int i11 = cyb.k7;
                c5.i(0.12f, i11);
                c5.d(s83Var5.i(i11), s83Var5.i(i11));
                b = 1;
                c5.setOnClickListener(new ue8(ze8Var, b));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            b = 1;
            str2 = null;
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = px7.p(ef8Var.c1, 0L, false);
            boolean e0 = NotificationsCustomSettingsActivity.e0(ef8Var.d2, ef8Var.c1);
            final s83 s83Var12 = s83Var8;
            long j2 = ef8Var.c1;
            int i12 = ef8Var.d2;
            if (j2 > 0) {
                ?? X12 = lj7.s1(i12).X1(Long.valueOf(ef8Var.c1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = lj7.s1(i12).M0(Long.valueOf(-ef8Var.c1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : rlc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str6 = trim;
            if (rlc.C(ef8Var.c1) || ef8Var.u0()) {
                ze8Var2 = this;
                str2 = null;
                nmbVar3 = nmbVar7;
            } else {
                if (e0) {
                    j = 0;
                    nmbVar3 = nmbVar7;
                    str2 = null;
                    chat2 = M03;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, hi6.M0(2131747505, null), false, s83Var12);
                    final byte b7 = 0;
                    z = false;
                    final TLRPC.Chat chat3 = chat;
                    user2 = user;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: xe8
                        public final /* synthetic */ ze8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b8 = b7;
                            String str7 = str6;
                            TLObject tLObject = chat3;
                            s83 s83Var13 = s83Var12;
                            String str8 = p;
                            ze8 ze8Var3 = this.b;
                            switch (b8) {
                                case 0:
                                    ef8 ef8Var2 = ze8Var3.x;
                                    lj7.s1(ef8Var2.d2).Z3.edit().putBoolean("stories_" + str8, false).apply();
                                    px7.n(ef8Var2.d2).c0(ef8Var2.c1, 0L, true);
                                    e41 V = new m41(ef8Var2.D0, s83Var13).V(Arrays.asList(tLObject), bm.V2(hi6.a0("NotificationsStoryMutedHint", null, 2131747504, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ze8 ze8Var4 = ef8Var2.U0;
                                    if (ze8Var4 != null) {
                                        ze8Var4.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ef8 ef8Var3 = ze8Var3.x;
                                    lj7.s1(ef8Var3.d2).Z3.edit().putBoolean("stories_" + str8, true).apply();
                                    px7.n(ef8Var3.d2).c0(ef8Var3.c1, 0L, true);
                                    e41 V2 = new m41(ef8Var3.D0, s83Var13).V(Arrays.asList(tLObject), bm.V2(hi6.a0("NotificationsStoryUnmutedHint", null, 2131747501, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ze8 ze8Var5 = ef8Var3.U0;
                                    if (ze8Var5 != null) {
                                        ze8Var5.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    s83Var12 = s83Var12;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    user2 = user;
                    z = false;
                    j = 0;
                    nmbVar3 = nmbVar7;
                    final TLRPC.Chat chat4 = chat;
                    chat2 = M03;
                    str2 = null;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, hi6.M0(2131747502, null), false, s83Var12);
                    final byte b8 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: xe8
                        public final /* synthetic */ ze8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b82 = b8;
                            String str7 = str6;
                            TLObject tLObject = chat4;
                            s83 s83Var13 = s83Var12;
                            String str8 = p;
                            ze8 ze8Var3 = this.b;
                            switch (b82) {
                                case 0:
                                    ef8 ef8Var2 = ze8Var3.x;
                                    lj7.s1(ef8Var2.d2).Z3.edit().putBoolean("stories_" + str8, false).apply();
                                    px7.n(ef8Var2.d2).c0(ef8Var2.c1, 0L, true);
                                    e41 V = new m41(ef8Var2.D0, s83Var13).V(Arrays.asList(tLObject), bm.V2(hi6.a0("NotificationsStoryMutedHint", null, 2131747504, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    ze8 ze8Var4 = ef8Var2.U0;
                                    if (ze8Var4 != null) {
                                        ze8Var4.a();
                                        break;
                                    }
                                    break;
                                default:
                                    ef8 ef8Var3 = ze8Var3.x;
                                    lj7.s1(ef8Var3.d2).Z3.edit().putBoolean("stories_" + str8, true).apply();
                                    px7.n(ef8Var3.d2).c0(ef8Var3.c1, 0L, true);
                                    e41 V2 = new m41(ef8Var3.D0, s83Var13).V(Arrays.asList(tLObject), bm.V2(hi6.a0("NotificationsStoryUnmutedHint", null, 2131747501, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    ze8 ze8Var5 = ef8Var3.U0;
                                    if (ze8Var5 != null) {
                                        ze8Var5.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    s83Var12 = s83Var12;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                py6.d0(ef8Var.d2).P0(true);
                boolean z10 = (user2 == null || user2.contact || !py6.d0(ef8Var.d2).I(ef8Var.c1)) ? z : true;
                if (ef8Var.c1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    z2 = (chat2 == null || bf2.r0(chat2)) ? z : true;
                    if (chat2 != null) {
                    }
                    z3 = z;
                }
                if (z10) {
                    ze8Var2 = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, hi6.M0(2131744308, str2), false, s83Var12).setOnClickListener(new ue8(ze8Var2, (byte) 3));
                } else {
                    ze8Var2 = this;
                    if (z2) {
                        if (z3) {
                            b3 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, hi6.M0(2131743472, str2), false, s83Var12).setOnClickListener(new ue8(ze8Var2, b3));
                            if (df8Var.f) {
                                s83Var6 = s83Var12;
                                nmbVar4 = nmbVar3;
                            } else {
                                s83Var6 = s83Var12;
                                nmbVar4 = nmbVar3;
                                final byte b9 = 1;
                                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, hi6.M0(2131746864, str2), false, s83Var12).setOnClickListener(new View.OnClickListener(ze8Var2) { // from class: ve8
                                    public final /* synthetic */ ze8 b;

                                    {
                                        this.b = ze8Var2;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b72 = b9;
                                        nmb nmbVar9 = nmbVar4;
                                        ze8 ze8Var3 = this.b;
                                        switch (b72) {
                                            case 0:
                                                ze8 ze8Var4 = ze8Var3.x.U0;
                                                if (ze8Var4 != null) {
                                                    ze8Var4.a();
                                                }
                                                nmbVar9.S();
                                                break;
                                            default:
                                                ze8 ze8Var5 = ze8Var3.x.U0;
                                                if (ze8Var5 != null) {
                                                    ze8Var5.a();
                                                }
                                                nmbVar9.S();
                                                break;
                                        }
                                    }
                                });
                            }
                            if (lj7.s1(ef8Var.d2).N3() && df8Var.e) {
                                boolean z11 = lj7.s1(ef8Var.d2).T3;
                                int i13 = 2131744066;
                                if (dlc.h(ef8Var.d2).p()) {
                                    if (z11) {
                                        i7 = R.drawable.menu_quality_sd;
                                        i13 = 2131744069;
                                    } else {
                                        i7 = R.drawable.menu_quality_hd;
                                    }
                                    String M05 = hi6.M0(i13, str2);
                                    nmbVar5 = nmbVar4;
                                    i4 = -16777216;
                                    i5 = R.drawable.msg_gallery_locked2;
                                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i7, M05, false, s83Var7).setOnClickListener(new x6(b3, ef8Var, z11));
                                } else {
                                    i4 = -16777216;
                                    nmbVar5 = nmbVar4;
                                    i5 = R.drawable.msg_gallery_locked2;
                                    Drawable drawable = ef8Var.getContext().getDrawable(i5);
                                    i6 = -1;
                                    drawable.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                                    td8 td8Var = new td8(ef8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                                    int M = bm.M(24.0f);
                                    int M2 = bm.M(24.0f);
                                    td8Var.e = M;
                                    td8Var.f = M2;
                                    int M3 = bm.M(1.0f);
                                    int i14 = -bm.M(2.0f);
                                    td8Var.s = M3;
                                    td8Var.w = i14;
                                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, hi6.M0(2131744066, str2), false, s83Var7);
                                    c8.setOnClickListener(new md8(ef8Var, (byte) 11));
                                    c8.setIcon(td8Var);
                                    if (ef8Var.D2 && ef8Var.t2 && !df8Var.f) {
                                        if (dlc.h(ef8Var.d2).p()) {
                                            s83Var5 = s83Var6;
                                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, hi6.M0(2131745569, str2), false, s83Var5).setOnClickListener(new ue8(ze8Var2, (byte) 6));
                                        } else {
                                            s83Var5 = s83Var6;
                                            if (!lj7.s1(ef8Var.d2).N3()) {
                                                context2 = context3;
                                                Drawable drawable2 = context2.getDrawable(i5);
                                                drawable2.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, i6, i4), PorterDuff.Mode.MULTIPLY));
                                                td8 td8Var2 = new td8(context2.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                                                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                                c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, hi6.M0(2131745569, str2), false, s83Var5);
                                                c9.setIcon(td8Var2);
                                                nmbVar6 = nmbVar5;
                                                c9.setOnClickListener(new tx4(ze8Var2, c9, nmbVar6, (byte) 15));
                                                if (!lj7.s1(ef8Var.d2).N3() && !ef8Var.e1) {
                                                    ef8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
                                                }
                                                if (ef8Var.v2) {
                                                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, hi6.M0(2131751721, str2), false, s83Var5).setOnClickListener(new ue8(ze8Var2, (byte) 7));
                                                }
                                                if (ef8Var.v2) {
                                                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, hi6.M0(2131752957, str2), false, s83Var5).setOnClickListener(new ue8(ze8Var2, (byte) 8));
                                                }
                                                storyItem4 = df8Var.a;
                                                if (storyItem4 != null) {
                                                    if (storyItem4.translated && TextUtils.equals(storyItem4.translatedLng, xdc.C0())) {
                                                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, hi6.M0(2131749025, str2), false, s83Var5).setOnClickListener(new ue8(ze8Var2, (byte) 9));
                                                    } else {
                                                        hfc hfcVar = lj7.s1(ef8Var.d2).l4;
                                                        TL_stories.StoryItem storyItem9 = df8Var.a;
                                                        hfcVar.getClass();
                                                        if (storyItem9 != null && !TextUtils.isEmpty(storyItem9.caption) && !qy3.d(storyItem9.caption) && ((storyItem9.detectedLng == null && storyItem9.translatedText != null && TextUtils.equals(storyItem9.translatedLng, xdc.C0())) || ((str5 = storyItem9.detectedLng) != null && !hfcVar.w(str5)))) {
                                                            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, hi6.M0(2131743514, str2), false, s83Var5).setOnClickListener(new ue8(ze8Var2, (byte) 10));
                                                            ze8Var2.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, df8Var.a);
                                                            if (!ef8Var.D2 && !rlc.C(ef8Var.c1) && !ef8Var.u0()) {
                                                                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, hi6.M0(2131745870, str2), false, s83Var5).setOnClickListener(new we8(ze8Var2, nmbVar6, s83Var5));
                                                            }
                                                            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                                            ze8Var = ze8Var2;
                                                            context = context2;
                                                            b = 1;
                                                        }
                                                    }
                                                }
                                                actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                                ze8Var2.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, df8Var.a);
                                                if (!ef8Var.D2) {
                                                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, hi6.M0(2131745870, str2), false, s83Var5).setOnClickListener(new we8(ze8Var2, nmbVar6, s83Var5));
                                                }
                                                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                                ze8Var = ze8Var2;
                                                context = context2;
                                                b = 1;
                                            }
                                        }
                                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                        context2 = context3;
                                    } else {
                                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                        context2 = context3;
                                        s83Var5 = s83Var6;
                                    }
                                    nmbVar6 = nmbVar5;
                                    if (!lj7.s1(ef8Var.d2).N3()) {
                                        ef8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
                                    }
                                    if (ef8Var.v2) {
                                    }
                                    if (ef8Var.v2) {
                                    }
                                    storyItem4 = df8Var.a;
                                    if (storyItem4 != null) {
                                    }
                                    actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                    ze8Var2.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, df8Var.a);
                                    if (!ef8Var.D2) {
                                    }
                                    actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                    ze8Var = ze8Var2;
                                    context = context2;
                                    b = 1;
                                }
                            } else {
                                i4 = -16777216;
                                nmbVar5 = nmbVar4;
                                i5 = R.drawable.msg_gallery_locked2;
                            }
                            i6 = -1;
                            if (ef8Var.D2) {
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            context2 = context3;
                            s83Var5 = s83Var6;
                            nmbVar6 = nmbVar5;
                            if (!lj7.s1(ef8Var.d2).N3()) {
                            }
                            if (ef8Var.v2) {
                            }
                            if (ef8Var.v2) {
                            }
                            storyItem4 = df8Var.a;
                            if (storyItem4 != null) {
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            ze8Var2.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, df8Var.a);
                            if (!ef8Var.D2) {
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            ze8Var = ze8Var2;
                            context = context2;
                            b = 1;
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, hi6.M0(2131754138, str2), false, s83Var12).setOnClickListener(new ue8(ze8Var2, (byte) 4));
                        }
                    }
                }
            }
            b3 = 5;
            if (df8Var.f) {
            }
            if (lj7.s1(ef8Var.d2).N3()) {
            }
            i4 = -16777216;
            nmbVar5 = nmbVar4;
            i5 = R.drawable.msg_gallery_locked2;
            i6 = -1;
            if (ef8Var.D2) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            context2 = context3;
            s83Var5 = s83Var6;
            nmbVar6 = nmbVar5;
            if (!lj7.s1(ef8Var.d2).N3()) {
            }
            if (ef8Var.v2) {
            }
            if (ef8Var.v2) {
            }
            storyItem4 = df8Var.a;
            if (storyItem4 != null) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            ze8Var2.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, df8Var.a);
            if (!ef8Var.D2) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            ze8Var = ze8Var2;
            context = context2;
            b = 1;
        }
        ?? r25 = (df8Var == null || (storyItem3 = df8Var.a) == null || (messageMedia = storyItem3.media) == null || (!ab7.X2(messageMedia.document) && ((photo = df8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
        if (df8Var != null) {
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            TL_stories.StoryItem storyItem10 = df8Var.a;
            if (storyItem10 != null && storyItem10.media_areas != null) {
                for (int i15 = 0; i15 < df8Var.a.media_areas.size(); i15++) {
                    TL_stories.MediaArea mediaArea2 = df8Var.a.media_areas.get(i15);
                    if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                        TLRPC.Reaction reaction = mediaArea2.reaction;
                        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                            TLRPC.Document e = qm.e(ef8Var.d2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                            if (e != null && (j12 = ab7.j1(e)) != null && !hashSet2.contains(Long.valueOf(j12.id))) {
                                hashSet2.add(Long.valueOf(j12.id));
                                arrayList2.add(j12);
                            }
                        }
                    }
                }
            }
            TL_stories.StoryItem storyItem11 = df8Var.a;
            if (storyItem11 == null || (arrayList = storyItem11.entities) == null || arrayList.isEmpty()) {
                agb agbVar = df8Var.b;
                if (agbVar != null && (dibVar = agbVar.c) != null) {
                    if (dibVar.T0 != null) {
                        for (int i16 = 0; i16 < df8Var.b.c.T0.size(); i16++) {
                            voc vocVar = (voc) df8Var.b.c.T0.get(i16);
                            if (vocVar.a == 4 && (mediaArea = vocVar.N) != null) {
                                TLRPC.Reaction reaction2 = mediaArea.reaction;
                                if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e2 = qm.e(ef8Var.d2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                    if (e2 != null && (j1 = ab7.j1(e2)) != null && !hashSet2.contains(Long.valueOf(j1.id))) {
                                        hashSet2.add(Long.valueOf(j1.id));
                                        arrayList2.add(j1);
                                    }
                                }
                            }
                        }
                    }
                    CharSequence charSequence = df8Var.b.c.C0;
                    if (charSequence instanceof Spanned) {
                        b2 = 0;
                        bn[] bnVarArr = (bn[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), bn.class);
                        if (bnVarArr != null) {
                            for (bn bnVar : bnVarArr) {
                                TLRPC.Document document = bnVar.document;
                                if (document == null) {
                                    document = qm.e(ef8Var.d2, bnVar.documentId);
                                }
                                if (document != null) {
                                    TLRPC.InputStickerSet j13 = ab7.j1(document);
                                    if (!hashSet2.contains(Long.valueOf(j13.id))) {
                                        hashSet2.add(Long.valueOf(j13.id));
                                        arrayList2.add(j13);
                                    }
                                }
                            }
                        }
                        r26 = arrayList2;
                    }
                }
            } else {
                for (int i17 = 0; i17 < df8Var.a.entities.size(); i17++) {
                    TLRPC.MessageEntity messageEntity = df8Var.a.entities.get(i17);
                    if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                        TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                        if (document2 == null) {
                            document2 = qm.e(ef8Var.d2, tL_messageEntityCustomEmoji.document_id);
                        }
                        if (document2 != null) {
                            TLRPC.InputStickerSet j14 = ab7.j1(document2);
                            if (!hashSet2.contains(Long.valueOf(j14.id))) {
                                hashSet2.add(Long.valueOf(j14.id));
                                arrayList2.add(j14);
                            }
                        }
                    }
                }
            }
            b2 = 0;
            r26 = arrayList2;
        } else {
            b2 = 0;
            r26 = str2;
        }
        if (r26 == 0 || r26.isEmpty()) {
            b = b2;
        }
        if (r25 == 0 && b == 0) {
            return;
        }
        l8 l8Var3 = new l8(cyb.B8, s83Var5, context);
        l8Var3.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, h3f.o(-1, 8));
        TLRPC.MessageMedia messageMedia3 = df8Var.a.media;
        TLObject tLObject = messageMedia3.document;
        if (tLObject == null) {
            tLObject = messageMedia3.photo;
        }
        vhb vhbVar = new vhb(ze8Var.r, ef8Var.d2, tLObject, df8Var.a, r25, r26, s83Var5);
        vhbVar.setOnClickListener(new ey5(ze8Var, vhbVar, (byte) 22));
        vhbVar.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(vhbVar, h3f.o(-1, -2));
    }

    @Override // i9
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.f3(new qe8(this, (byte) 3));
        }
        ef8 ef8Var = this.x;
        ef8Var.U0 = null;
        ef8Var.T0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        df8 df8Var;
        boolean z2 = this.f;
        ef8 ef8Var = this.x;
        if (!z2 || ((df8Var = ef8Var.p1) != null && df8Var.b != null)) {
            ef8Var.d3 = null;
            ef8Var.e3 = null;
            return;
        }
        Context context = ef8Var.getContext();
        as8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final xt4 xt4Var = new xt4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
        v37 v37Var = new v37((byte) 22);
        c8[] c8VarArr = new c8[5];
        v37Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        v37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, hi6.M0(2131753742, null), false, null);
        c.setOnClickListener(new g80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(bm.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (hi6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = bm.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        v37Var.c = x7Var;
        x7Var.setMinimumWidth(bm.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new la2(xt4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, h3f.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(bm.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (hi6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = bm.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, hi6.M0(2131744823, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                xt4 xt4Var2 = xt4Var;
                switch (b3) {
                    case 0:
                        xt4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        xt4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        xt4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        xt4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        xt4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, hi6.M0(2131744826, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                xt4 xt4Var2 = xt4Var;
                switch (b32) {
                    case 0:
                        xt4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        xt4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        xt4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        xt4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        xt4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, hi6.M0(2131744827, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                xt4 xt4Var2 = xt4Var;
                switch (b32) {
                    case 0:
                        xt4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        xt4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        xt4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        xt4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        xt4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, hi6.M0(2131744830, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                xt4 xt4Var2 = xt4Var;
                switch (b32) {
                    case 0:
                        xt4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        xt4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        xt4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        xt4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        xt4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, hi6.M0(2131744824, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: pj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                xt4 xt4Var2 = xt4Var;
                switch (b32) {
                    case 0:
                        xt4Var2.T(true, true, 0.2f);
                        break;
                    case 1:
                        xt4Var2.T(true, true, 0.5f);
                        break;
                    case 2:
                        xt4Var2.T(true, true, 1.0f);
                        break;
                    case 3:
                        xt4Var2.T(true, true, 1.5f);
                        break;
                    default:
                        xt4Var2.T(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        ef8Var.d3 = v37Var;
        v37Var.x0(true, nmb.B1);
        Context context2 = ef8Var.getContext();
        s83 s83Var = this.d;
        c8 c8Var = new c8(0, s83Var, context2, false, false);
        ef8Var.e3 = c8Var;
        c8Var.k(hi6.M0(2131744831, null), R.drawable.msg_speed, null);
        ef8Var.a1(true);
        ef8Var.e3.setMinimumWidth(bm.M(196.0f));
        ef8Var.e3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(ef8Var.e3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ef8Var.e3.getLayoutParams();
        if (hi6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = bm.M(48.0f);
        ef8Var.e3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) ef8Var.d3.b);
        c8 c8Var2 = ef8Var.e3;
        c8Var2.Q = new te8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new ue8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(cyb.B8, s83Var, ef8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, h3f.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        ef8 ef8Var = this.x;
        if (!ef8Var.e1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = lj7.s1(ef8Var.d2).M0(Long.valueOf(-ef8Var.c1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = lj7.s1(ef8Var.d2).N0(M0.id);
        if (N0 == null) {
            N0 = zl7.a0(ef8Var.d2).H0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, hi6.M0(2131743097, null), false, this.d).setOnClickListener(new wg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 14));
    }
}
