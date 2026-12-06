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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yc8 extends h9 {
    public boolean c;
    public final /* synthetic */ b83 d;
    public final /* synthetic */ dkb e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ bd8 s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ dd8 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc8(dd8 dd8Var, Context context, b83 b83Var, b83 b83Var2, dkb dkbVar, boolean z, boolean z2, boolean z3, Context context2, bd8 bd8Var, boolean[] zArr) {
        super(context, b83Var, true);
        this.x = dd8Var;
        this.d = b83Var2;
        this.e = dkbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = bd8Var;
        this.w = zArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:260:0x0155, code lost:
    
        if (r14.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0143, code lost:
    
        if (r8.stories_hidden != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0157, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x091f, code lost:
    
        if (r2.bot_can_edit != false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x094a, code lost:
    
        if (r2.delete_stories != false) goto L339;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0954, code lost:
    
        if (r0.delete_stories != false) goto L339;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0b46  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042e  */
    /* JADX WARN: Type inference failed for: r1v199, types: [org.telegram.tgnet.TLRPC$User] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v4 */
    @Override // h9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        Context context;
        TL_stories.StoryItem storyItem;
        b83 b83Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        TL_stories.StoryItem storyItem2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3;
        b83 b83Var2;
        b83 b83Var3;
        String M0;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4;
        final yc8 yc8Var;
        b83 b83Var4;
        String str;
        int i;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5;
        b83 b83Var5;
        ArrayList arrayList;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6;
        byte b;
        ne6 ne6Var;
        TLRPC.GroupCall groupCall;
        ne6 ne6Var2;
        String str2;
        String M02;
        int i2;
        String str3;
        int i3;
        ?? r24;
        ArrayList arrayList2;
        TLObject tLObject;
        ufb ufbVar;
        um[] umVarArr;
        int i4;
        TL_stories.MediaArea mediaArea;
        TLRPC.InputStickerSet j1;
        ArrayList<TLRPC.MessageEntity> arrayList3;
        TLRPC.InputStickerSet j12;
        TL_stories.StoryItem storyItem3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Photo photo;
        TLRPC.Chat M03;
        TLRPC.Chat chat;
        TLRPC.User user;
        String str4;
        dkb dkbVar;
        b83 b83Var6;
        final dkb dkbVar2;
        int i5;
        int i6;
        int i7;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7;
        TL_stories.StoryItem storyItem4;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8;
        String str5;
        int i8;
        TLRPC.User user2;
        long j;
        TLRPC.Chat chat2;
        boolean z;
        boolean z2;
        boolean z3;
        dd8 dd8Var = this.x;
        b83 b83Var7 = dd8Var.b0;
        cd8 cd8Var = dd8Var.o1;
        boolean z4 = this.h;
        Context context2 = this.r;
        final dkb dkbVar3 = this.e;
        b83 b83Var8 = this.d;
        if (z4 || cd8Var.b != null) {
            context = context2;
            TL_stories.StoryItem storyItem5 = cd8Var.a;
            if (cd8Var.b != null) {
                storyItem = storyItem5;
                b83Var = b83Var8;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_cancel, fg6.M0(2131752563, null), false, b83Var8).setOnClickListener(new tc8(this, (byte) 0));
            } else {
                storyItem = storyItem5;
                b83Var = b83Var8;
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            }
            if (storyItem == null) {
                return;
            }
            if ((dd8Var.c1 || dd8Var.s1.g(dd8Var.b1)) && !cd8Var.f && (storyItem2 = cd8Var.a) != null) {
                HashSet hashSet = storyItem2.albums != null ? new HashSet(storyItem2.albums) : new HashSet();
                sy5 sy5Var = new sy5(actionBarPopupWindow$ActionBarPopupWindowLayout2, b83Var);
                sy5Var.b(R.drawable.ic_ab_back, fg6.M0(2131753741, null), new hy2(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 1), false);
                sy5Var.k();
                kdb A = dd8Var.getStoriesController().A(dd8Var.b1, true);
                kdb A2 = dd8Var.s1.A(dd8Var.b1, false);
                b83 b83Var9 = b83Var;
                b83Var = b83Var9;
                sy5.e(sy5Var, A, hashSet, A2 != null && A2.a(), new ic8(this, b83Var, storyItem2, (byte) 2), new ov0((Object) this, (Object) hashSet, (Object) storyItem2, (Object) b83Var9, (byte) 16));
                int b2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.b(sy5Var.I);
                c8 c8Var = new c8(0, b83Var, dd8Var.getContext(), false, false);
                dd8Var.e3 = c8Var;
                c8Var.k(fg6.M0(2131744404, null), R.drawable.menu_album_add, null);
                c8 c8Var2 = dd8Var.e3;
                c8Var2.Q = new sc8(actionBarPopupWindow$ActionBarPopupWindowLayout2, b2, (byte) 1);
                c8Var2.setOnClickListener(new tc8(this, (byte) 15));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(dd8Var.e3);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.c = true;
                l8 l8Var = new l8(svb.H8, b83Var, dd8Var.getContext());
                l8Var.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout2.a(l8Var, n0f.o(-1, 8));
            }
            byte b3 = 13;
            if (dd8Var.c1) {
                boolean isEmpty = storyItem.privacy.isEmpty();
                int i9 = dd8Var.c2;
                mhb mhbVar = isEmpty ? new mhb(3, i9, new ArrayList()) : new mhb(i9, storyItem.privacy);
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                b83Var2 = b83Var;
                c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_view_file, fg6.M0(2131742378, null), false, b83Var2);
                c.setSubtext(mhbVar.toString());
                c.setOnClickListener(new j05(this, mhbVar, storyItem, b3));
                c.setItemHeight(56);
            } else {
                actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                b83Var2 = b83Var;
            }
            r(actionBarPopupWindow$ActionBarPopupWindowLayout3, false);
            if (dd8Var.c1 || this.f) {
                l8 l8Var2 = new l8(svb.H8, b83Var2, dd8Var.getContext());
                l8Var2.setTag(R.id.fit_width_tag, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout3.a(l8Var2, n0f.o(-1, 8));
            }
            if (!dd8Var.C2 && !cd8Var.f && ((dd8Var.u0() || qh7.s1(dd8Var.c2).l5()) && this.n)) {
                c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, R.drawable.msg_edit, fg6.M0(dd8Var.u0() ? 2131751246 : 2131751178, null), false, b83Var2);
                dd8Var.S0 = c2;
                b83 b83Var10 = b83Var2;
                b83Var2 = b83Var10;
                c2.setOnClickListener(new bi(this, b83Var10, this.r, dkbVar3, this.s, (byte) 12));
                if (dd8Var.s1.L(dd8Var.b1) && cd8Var.e && !fma.b()) {
                    dd8Var.S0.setAlpha(0.5f);
                }
            }
            TL_stories.StoryItem storyItem6 = cd8Var.a;
            if (storyItem6 == null || !cd8Var.e || cd8Var.f || !(storyItem6.pinned || dd8Var.v0())) {
                b83Var3 = b83Var2;
            } else {
                b83Var3 = b83Var2;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_cover_stories, fg6.M0(2131744270, null), false, b83Var2).setOnClickListener(new bi(this, this.r, storyItem, dkbVar3, this.s, (byte) 13));
            }
            if ((dd8Var.c1 || (dd8Var.d1 && qh7.s1(dd8Var.c2).O1().g(storyItem.dialogId))) && !cd8Var.f) {
                boolean z5 = storyItem.pinned;
                boolean z6 = !z5;
                if (dd8Var.c1) {
                    if (z5) {
                        str = null;
                        i = 2131754122;
                    } else {
                        i = 2131745582;
                        str = null;
                    }
                    M0 = fg6.M0(i, str);
                } else {
                    M0 = fg6.M0(!z5 ? 2131745583 : 2131745987, null);
                }
                b83 b83Var11 = b83Var3;
                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, !z5 ? R.drawable.msg_save_story : R.drawable.menu_unsave_story, M0, false, b83Var11);
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                i93 i93Var = new i93(this, storyItem, z6, b83Var11, (byte) 5);
                yc8Var = this;
                b83Var4 = b83Var11;
                c3.setOnClickListener(i93Var);
            } else {
                yc8Var = this;
                actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                b83Var4 = b83Var3;
            }
            yc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout4, storyItem);
            if (dd8Var.C2 || cd8Var.f) {
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                b83Var5 = b83Var4;
            } else {
                if (cd8Var.e) {
                    i3 = 2131745581;
                    str3 = null;
                } else {
                    str3 = null;
                    i3 = 2131745612;
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                b83Var5 = b83Var4;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_gallery, fg6.M0(i3, str3), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 11));
            }
            if (!qh7.s1(dd8Var.c2).N3() && !cd8Var.f && !dd8Var.d1) {
                dd8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout5);
            }
            if (dd8Var.d1 && dd8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout5, R.drawable.msg_link, fg6.M0(2131751720, null), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 12));
            }
            if (dd8Var.u2) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, fg6.M0(2131752956, null), false, b83Var5).setOnClickListener(new tc8(yc8Var, b3));
            }
            TL_stories.StoryItem storyItem7 = cd8Var.a;
            if (storyItem7 != null) {
                TLRPC.MessageMedia messageMedia2 = storyItem7.media;
                if ((messageMedia2 instanceof TLRPC.TL_messageMediaVideoStream) && (ne6Var2 = ne6.N) != null && ne6Var2.i(((TLRPC.TL_messageMediaVideoStream) messageMedia2).call)) {
                    ne6 ne6Var3 = ne6.N;
                    boolean z7 = ne6Var3 != null && ne6Var3.r();
                    if (z7) {
                        str2 = null;
                        M02 = fg6.M0(2131743446, null);
                        i2 = R.drawable.msg_voice_unmuted;
                    } else {
                        str2 = null;
                        M02 = fg6.M0(2131748058, null);
                        i2 = R.drawable.msg_voice_muted;
                    }
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i2, M02, false, b83Var5).setOnClickListener(new x6((byte) 6, yc8Var, z7));
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_camera_retake, fg6.M0(2131754747, str2), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 14));
                }
            }
            if (cd8Var.f) {
                final byte b4 = 0;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, fg6.M0(2131746897, null), false, b83Var5).setOnClickListener(new View.OnClickListener(yc8Var) { // from class: uc8
                    public final /* synthetic */ yc8 b;

                    {
                        this.b = yc8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b5 = b4;
                        dkb dkbVar4 = dkbVar3;
                        yc8 yc8Var2 = this.b;
                        switch (b5) {
                            case 0:
                                yc8 yc8Var3 = yc8Var2.x.T0;
                                if (yc8Var3 != null) {
                                    yc8Var3.a();
                                }
                                dkbVar4.S();
                                break;
                            default:
                                yc8 yc8Var4 = yc8Var2.x.T0;
                                if (yc8Var4 != null) {
                                    yc8Var4.a();
                                }
                                dkbVar4.S();
                                break;
                        }
                    }
                });
            }
            if (cd8Var.f && (dd8Var.b1 == uic.h(dd8Var.c2).e() || se2.w(14, qh7.s1(dd8Var.c2).M0(Long.valueOf(-dd8Var.b1))) || ((ne6Var = dkbVar3.B0) != null && cd8Var.i(ne6Var.j()) && (groupCall = dkbVar3.B0.s) != null && groupCall.creator))) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_settings_old, fg6.M0(2131748534, null), false, b83Var5).setOnClickListener(new vc8(yc8Var, b83Var5, dkbVar3, (byte) 0));
            }
            if (cd8Var.f) {
                c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_remove, fg6.M0(2131748564, null), false, b83Var5);
                int i10 = svb.q7;
                c4.i(0.12f, i10);
                c4.d(b83Var5.j(i10), b83Var5.j(i10));
                c4.setOnClickListener(new vc8(yc8Var, b83Var5, dkbVar3, (byte) 1));
            }
            if (!cd8Var.f) {
                if (!dd8Var.c1) {
                    vdb O1 = qh7.s1(dd8Var.c2).O1();
                    TL_stories.StoryItem storyItem8 = cd8Var.a;
                    int i11 = O1.a;
                    if (storyItem8 != null) {
                        if (storyItem8.dialogId != uic.h(i11).e()) {
                            if (storyItem8.dialogId > 0) {
                                TLRPC.User X1 = qh7.s1(i11).X1(Long.valueOf(storyItem8.dialogId));
                                if (X1 != null) {
                                    if (X1.bot) {
                                    }
                                }
                            }
                            if (storyItem8.dialogId < 0) {
                                TLRPC.Chat M04 = qh7.s1(i11).M0(Long.valueOf(-storyItem8.dialogId));
                                if (M04 != null) {
                                    if (!M04.creator) {
                                        boolean z8 = storyItem8.out;
                                        if (z8) {
                                            TLRPC.TL_chatAdminRights tL_chatAdminRights = M04.admin_rights;
                                            if (tL_chatAdminRights != null) {
                                                if (!tL_chatAdminRights.post_stories) {
                                                }
                                            }
                                        }
                                        if (!z8) {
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
                arrayList = null;
                actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, R.drawable.msg_delete, fg6.M0(2131751556, null), false, b83Var5);
                int i12 = svb.q7;
                c5.i(0.12f, i12);
                c5.d(b83Var5.j(i12), b83Var5.j(i12));
                b = 1;
                c5.setOnClickListener(new tc8(yc8Var, b));
                r24 = (cd8Var != null || (storyItem3 = cd8Var.a) == null || (messageMedia = storyItem3.media) == null || (!k97.W2(messageMedia.document) && ((photo = cd8Var.a.media.photo) == null || !photo.has_stickers))) ? 0 : b;
                if (cd8Var == null) {
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    TL_stories.StoryItem storyItem9 = cd8Var.a;
                    if (storyItem9 != null && storyItem9.media_areas != null) {
                        for (int i13 = 0; i13 < cd8Var.a.media_areas.size(); i13++) {
                            TL_stories.MediaArea mediaArea2 = cd8Var.a.media_areas.get(i13);
                            if (mediaArea2 instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                                TLRPC.Reaction reaction = mediaArea2.reaction;
                                if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
                                    TLRPC.Document e = jm.e(dd8Var.c2, ((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
                                    if (e != null && (j12 = k97.j1(e)) != null && !hashSet2.contains(Long.valueOf(j12.id))) {
                                        hashSet2.add(Long.valueOf(j12.id));
                                        arrayList4.add(j12);
                                    }
                                }
                            }
                        }
                    }
                    TL_stories.StoryItem storyItem10 = cd8Var.a;
                    if (storyItem10 == null || (arrayList3 = storyItem10.entities) == null || arrayList3.isEmpty()) {
                        udb udbVar = cd8Var.b;
                        if (udbVar != null && (ufbVar = udbVar.c) != null) {
                            if (ufbVar.T0 != null) {
                                for (int i14 = 0; i14 < cd8Var.b.c.T0.size(); i14++) {
                                    jmc jmcVar = (jmc) cd8Var.b.c.T0.get(i14);
                                    if (jmcVar.a == 4 && (mediaArea = jmcVar.N) != null) {
                                        TLRPC.Reaction reaction2 = mediaArea.reaction;
                                        if (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) {
                                            TLRPC.Document e2 = jm.e(dd8Var.c2, ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id);
                                            if (e2 != null && (j1 = k97.j1(e2)) != null && !hashSet2.contains(Long.valueOf(j1.id))) {
                                                hashSet2.add(Long.valueOf(j1.id));
                                                arrayList4.add(j1);
                                            }
                                        }
                                    }
                                }
                            }
                            CharSequence charSequence = cd8Var.b.c.C0;
                            if ((charSequence instanceof Spanned) && (umVarArr = (um[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), um.class)) != null) {
                                int i15 = 0;
                                while (i15 < umVarArr.length) {
                                    um umVar = umVarArr[i15];
                                    TLRPC.Document document = umVar.document;
                                    if (document == null) {
                                        i4 = i15;
                                        document = jm.e(dd8Var.c2, umVar.documentId);
                                    } else {
                                        i4 = i15;
                                    }
                                    if (document != null) {
                                        TLRPC.InputStickerSet j13 = k97.j1(document);
                                        if (!hashSet2.contains(Long.valueOf(j13.id))) {
                                            hashSet2.add(Long.valueOf(j13.id));
                                            arrayList4.add(j13);
                                        }
                                    }
                                    i15 = i4 + 1;
                                }
                            }
                        }
                    } else {
                        for (int i16 = 0; i16 < cd8Var.a.entities.size(); i16++) {
                            TLRPC.MessageEntity messageEntity = cd8Var.a.entities.get(i16);
                            if (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = (TLRPC.TL_messageEntityCustomEmoji) messageEntity;
                                TLRPC.Document document2 = tL_messageEntityCustomEmoji.document;
                                if (document2 == null) {
                                    document2 = jm.e(dd8Var.c2, tL_messageEntityCustomEmoji.document_id);
                                }
                                if (document2 != null) {
                                    TLRPC.InputStickerSet j14 = k97.j1(document2);
                                    if (!hashSet2.contains(Long.valueOf(j14.id))) {
                                        hashSet2.add(Long.valueOf(j14.id));
                                        arrayList4.add(j14);
                                    }
                                }
                            }
                        }
                    }
                    arrayList2 = arrayList4;
                } else {
                    arrayList2 = arrayList;
                }
                byte b5 = (arrayList2 != null || arrayList2.isEmpty()) ? (byte) 0 : b;
                if (r24 == 0 || b5 != 0) {
                    l8 l8Var3 = new l8(svb.H8, b83Var5, context);
                    l8Var3.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var3, n0f.o(-1, 8));
                    TLRPC.MessageMedia messageMedia3 = cd8Var.a.media;
                    tLObject = messageMedia3.document;
                    if (tLObject == null) {
                        tLObject = messageMedia3.photo;
                    }
                    mfb mfbVar = new mfb(yc8Var.r, dd8Var.c2, tLObject, cd8Var.a, r24, arrayList2, b83Var5);
                    mfbVar.setOnClickListener(new hy5(yc8Var, mfbVar, (byte) 20));
                    mfbVar.setTag(R.id.fit_width_tag, 1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout6.a(mfbVar, n0f.o(-1, -2));
                }
                return;
            }
        } else {
            r(actionBarPopupWindow$ActionBarPopupWindowLayout, true);
            final String p = xv7.p(dd8Var.b1, 0L, false);
            boolean d0 = NotificationsCustomSettingsActivity.d0(dd8Var.c2, dd8Var.b1);
            final b83 b83Var12 = b83Var8;
            long j2 = dd8Var.b1;
            int i17 = dd8Var.c2;
            if (j2 > 0) {
                ?? X12 = qh7.s1(i17).X1(Long.valueOf(dd8Var.b1));
                chat = X12;
                M03 = null;
                user = X12;
            } else {
                M03 = qh7.s1(i17).M0(Long.valueOf(-dd8Var.b1));
                chat = M03;
                user = null;
            }
            String trim = user == null ? M03 == null ? "" : M03.title : ijc.k(user, true).trim();
            int indexOf = trim.indexOf(" ");
            if (indexOf > 0) {
                trim = trim.substring(0, indexOf);
            }
            final String str6 = trim;
            byte b6 = 5;
            if (ijc.C(dd8Var.b1) || dd8Var.u0()) {
                yc8Var = this;
                str4 = null;
                dkbVar = dkbVar3;
            } else {
                if (d0) {
                    j = 0;
                    dkbVar = dkbVar3;
                    c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_mute, fg6.M0(2131747538, null), false, b83Var12);
                    final byte b7 = 0;
                    user2 = user;
                    final TLRPC.Chat chat3 = chat;
                    z = false;
                    str4 = null;
                    chat2 = M03;
                    View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: wc8
                        public final /* synthetic */ yc8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b8 = b7;
                            String str7 = str6;
                            TLObject tLObject2 = chat3;
                            b83 b83Var13 = b83Var12;
                            String str8 = p;
                            yc8 yc8Var2 = this.b;
                            switch (b8) {
                                case 0:
                                    dd8 dd8Var2 = yc8Var2.x;
                                    qh7.s1(dd8Var2.c2).Z3.edit().putBoolean("stories_" + str8, false).apply();
                                    xv7.n(dd8Var2.c2).c0(dd8Var2.b1, 0L, true);
                                    z31 V = new h41(dd8Var2.C0, b83Var13).V(Arrays.asList(tLObject2), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    yc8 yc8Var3 = dd8Var2.T0;
                                    if (yc8Var3 != null) {
                                        yc8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    dd8 dd8Var3 = yc8Var2.x;
                                    qh7.s1(dd8Var3.c2).Z3.edit().putBoolean("stories_" + str8, true).apply();
                                    xv7.n(dd8Var3.c2).c0(dd8Var3.b1, 0L, true);
                                    z31 V2 = new h41(dd8Var3.C0, b83Var13).V(Arrays.asList(tLObject2), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    yc8 yc8Var4 = dd8Var3.T0;
                                    if (yc8Var4 != null) {
                                        yc8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    b83Var12 = b83Var12;
                    c6.setOnClickListener(onClickListener);
                    c6.setMultiline(false);
                } else {
                    user2 = user;
                    str4 = null;
                    j = 0;
                    dkbVar = dkbVar3;
                    final TLRPC.Chat chat4 = chat;
                    chat2 = M03;
                    z = false;
                    c8 c7 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unmute, fg6.M0(2131747535, null), false, b83Var12);
                    final byte b8 = 1;
                    View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: wc8
                        public final /* synthetic */ yc8 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b82 = b8;
                            String str7 = str6;
                            TLObject tLObject2 = chat4;
                            b83 b83Var13 = b83Var12;
                            String str8 = p;
                            yc8 yc8Var2 = this.b;
                            switch (b82) {
                                case 0:
                                    dd8 dd8Var2 = yc8Var2.x;
                                    qh7.s1(dd8Var2.c2).Z3.edit().putBoolean("stories_" + str8, false).apply();
                                    xv7.n(dd8Var2.c2).c0(dd8Var2.b1, 0L, true);
                                    z31 V = new h41(dd8Var2.C0, b83Var13).V(Arrays.asList(tLObject2), ul.U2(fg6.a0("NotificationsStoryMutedHint", null, 2131747537, str7)), null, null);
                                    V.a = 2;
                                    V.j();
                                    yc8 yc8Var3 = dd8Var2.T0;
                                    if (yc8Var3 != null) {
                                        yc8Var3.a();
                                        break;
                                    }
                                    break;
                                default:
                                    dd8 dd8Var3 = yc8Var2.x;
                                    qh7.s1(dd8Var3.c2).Z3.edit().putBoolean("stories_" + str8, true).apply();
                                    xv7.n(dd8Var3.c2).c0(dd8Var3.b1, 0L, true);
                                    z31 V2 = new h41(dd8Var3.C0, b83Var13).V(Arrays.asList(tLObject2), ul.U2(fg6.a0("NotificationsStoryUnmutedHint", null, 2131747534, str7)), null, null);
                                    V2.a = 2;
                                    V2.j();
                                    yc8 yc8Var4 = dd8Var3.T0;
                                    if (yc8Var4 != null) {
                                        yc8Var4.a();
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    b83Var12 = b83Var12;
                    c7.setOnClickListener(onClickListener2);
                    c7.setMultiline(false);
                }
                yw6.d0(dd8Var.c2).P0(true);
                boolean z9 = (user2 == null || user2.contact || !yw6.d0(dd8Var.c2).I(dd8Var.b1)) ? z : true;
                if (dd8Var.b1 > j) {
                    z2 = (user2 == null || !user2.contact) ? z : true;
                    if (user2 != null) {
                    }
                    z3 = z;
                } else {
                    z2 = (chat2 == null || se2.r0(chat2)) ? z : true;
                    if (chat2 != null) {
                    }
                    z3 = z;
                }
                if (z9) {
                    yc8Var = this;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_delete, fg6.M0(2131744347, str4), false, b83Var12).setOnClickListener(new tc8(yc8Var, (byte) 3));
                } else {
                    yc8Var = this;
                    if (z2) {
                        if (z3) {
                            b6 = 5;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_unarchive, fg6.M0(2131743511, str4), false, b83Var12).setOnClickListener(new tc8(yc8Var, b6));
                        } else {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_archive, fg6.M0(2131754138, str4), false, b83Var12).setOnClickListener(new tc8(yc8Var, (byte) 4));
                        }
                    }
                }
                b6 = 5;
            }
            if (cd8Var.f) {
                b83Var6 = b83Var12;
                dkbVar2 = dkbVar;
                final byte b9 = 1;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_video_pip, fg6.M0(2131746897, str4), false, b83Var12).setOnClickListener(new View.OnClickListener(yc8Var) { // from class: uc8
                    public final /* synthetic */ yc8 b;

                    {
                        this.b = yc8Var;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b52 = b9;
                        dkb dkbVar4 = dkbVar2;
                        yc8 yc8Var2 = this.b;
                        switch (b52) {
                            case 0:
                                yc8 yc8Var3 = yc8Var2.x.T0;
                                if (yc8Var3 != null) {
                                    yc8Var3.a();
                                }
                                dkbVar4.S();
                                break;
                            default:
                                yc8 yc8Var4 = yc8Var2.x.T0;
                                if (yc8Var4 != null) {
                                    yc8Var4.a();
                                }
                                dkbVar4.S();
                                break;
                        }
                    }
                });
            } else {
                b83Var6 = b83Var12;
                dkbVar2 = dkbVar;
            }
            if (qh7.s1(dd8Var.c2).N3() || !cd8Var.e) {
                i5 = -16777216;
                i6 = R.drawable.msg_gallery_locked2;
            } else {
                boolean z10 = qh7.s1(dd8Var.c2).T3;
                int i18 = 2131744105;
                if (uic.h(dd8Var.c2).p()) {
                    if (z10) {
                        i8 = R.drawable.menu_quality_sd;
                        i18 = 2131744108;
                    } else {
                        i8 = R.drawable.menu_quality_hd;
                    }
                    String M05 = fg6.M0(i18, str4);
                    i6 = R.drawable.msg_gallery_locked2;
                    i5 = -16777216;
                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i8, M05, false, b83Var7).setOnClickListener(new x6(b6, dd8Var, z10));
                } else {
                    i5 = -16777216;
                    i6 = R.drawable.msg_gallery_locked2;
                    Drawable drawable = dd8Var.getContext().getDrawable(i6);
                    i7 = -1;
                    drawable.setColorFilter(new PorterDuffColorFilter(qo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                    sb8 sb8Var = new sb8(dd8Var.getContext().getDrawable(R.drawable.menu_quality_hd2), drawable, (byte) 1);
                    int M = ul.M(24.0f);
                    int M2 = ul.M(24.0f);
                    sb8Var.e = M;
                    sb8Var.f = M2;
                    int M3 = ul.M(1.0f);
                    int i19 = -ul.M(2.0f);
                    sb8Var.s = M3;
                    sb8Var.w = i19;
                    c8 c8 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.menu_quality_hd, fg6.M0(2131744105, null), false, b83Var7);
                    c8.setOnClickListener(new lb8(dd8Var, (byte) 11));
                    c8.setIcon(sb8Var);
                    if (dd8Var.C2 && dd8Var.s2 && !cd8Var.f) {
                        if (uic.h(dd8Var.c2).p()) {
                            b83Var5 = b83Var6;
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_gallery, fg6.M0(2131745602, null), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 6));
                        } else {
                            b83Var5 = b83Var6;
                            if (!qh7.s1(dd8Var.c2).N3()) {
                                context = context2;
                                Drawable drawable2 = context.getDrawable(i6);
                                drawable2.setColorFilter(new PorterDuffColorFilter(qo2.f(0.5f, i7, i5), PorterDuff.Mode.MULTIPLY));
                                sb8 sb8Var2 = new sb8(context.getDrawable(R.drawable.msg_gallery_locked1), drawable2, (byte) 2);
                                actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                c8 c9 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_gallery, fg6.M0(2131745602, null), false, b83Var5);
                                c9.setIcon(sb8Var2);
                                c9.setOnClickListener(new j05(yc8Var, c9, dkbVar2, (byte) 14));
                            }
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        context = context2;
                    } else {
                        actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        context = context2;
                        b83Var5 = b83Var6;
                    }
                    if (!qh7.s1(dd8Var.c2).N3() && !dd8Var.d1) {
                        dd8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    }
                    if (dd8Var.u2) {
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout7, R.drawable.msg_link2, fg6.M0(2131751720, null), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 7));
                    }
                    if (dd8Var.u2) {
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_shareout, fg6.M0(2131752956, null), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 8));
                    }
                    storyItem4 = cd8Var.a;
                    if (storyItem4 != null) {
                        if (storyItem4.translated && TextUtils.equals(storyItem4.translatedLng, jbc.C0())) {
                            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_translate, fg6.M0(2131749051, null), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 9));
                        } else {
                            tcc tccVar = qh7.s1(dd8Var.c2).l4;
                            TL_stories.StoryItem storyItem11 = cd8Var.a;
                            tccVar.getClass();
                            if (storyItem11 != null && !TextUtils.isEmpty(storyItem11.caption) && !yx3.d(storyItem11.caption) && ((storyItem11.detectedLng == null && storyItem11.translatedText != null && TextUtils.equals(storyItem11.translatedLng, jbc.C0())) || ((str5 = storyItem11.detectedLng) != null && !tccVar.w(str5)))) {
                                actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_translate, fg6.M0(2131743553, null), false, b83Var5).setOnClickListener(new tc8(yc8Var, (byte) 10));
                                yc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, cd8Var.a);
                                if (!dd8Var.C2 && !ijc.C(dd8Var.b1) && !dd8Var.u0()) {
                                    t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, fg6.M0(2131745903, null), false, b83Var5).setOnClickListener(new vc8(yc8Var, dkbVar2, b83Var5));
                                }
                            }
                        }
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    yc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, cd8Var.a);
                    if (!dd8Var.C2) {
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout8, R.drawable.msg_report, fg6.M0(2131745903, null), false, b83Var5).setOnClickListener(new vc8(yc8Var, dkbVar2, b83Var5));
                    }
                }
            }
            i7 = -1;
            if (dd8Var.C2) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            context = context2;
            b83Var5 = b83Var6;
            if (!qh7.s1(dd8Var.c2).N3()) {
                dd8Var.m0(actionBarPopupWindow$ActionBarPopupWindowLayout7);
            }
            if (dd8Var.u2) {
            }
            if (dd8Var.u2) {
            }
            storyItem4 = cd8Var.a;
            if (storyItem4 != null) {
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            yc8Var.s(actionBarPopupWindow$ActionBarPopupWindowLayout8, cd8Var.a);
            if (!dd8Var.C2) {
            }
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout;
        arrayList = null;
        b = 1;
        if (cd8Var != null) {
        }
        if (cd8Var == null) {
        }
        if (arrayList2 != null) {
        }
        if (r24 == 0) {
        }
        l8 l8Var32 = new l8(svb.H8, b83Var5, context);
        l8Var32.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(l8Var32, n0f.o(-1, 8));
        TLRPC.MessageMedia messageMedia32 = cd8Var.a.media;
        tLObject = messageMedia32.document;
        if (tLObject == null) {
        }
        mfb mfbVar2 = new mfb(yc8Var.r, dd8Var.c2, tLObject, cd8Var.a, r24, arrayList2, b83Var5);
        mfbVar2.setOnClickListener(new hy5(yc8Var, mfbVar2, (byte) 20));
        mfbVar2.setTag(R.id.fit_width_tag, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout6.a(mfbVar2, n0f.o(-1, -2));
    }

    @Override // h9
    public final void k() {
        if (!this.c && !this.w[0]) {
            ul.e3(new pc8(this, (byte) 3));
        }
        dd8 dd8Var = this.x;
        dd8Var.T0 = null;
        dd8Var.S0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        cd8 cd8Var;
        boolean z2 = this.f;
        dd8 dd8Var = this.x;
        if (!z2 || ((cd8Var = dd8Var.o1) != null && cd8Var.b != null)) {
            dd8Var.c3 = null;
            dd8Var.d3 = null;
            return;
        }
        Context context = dd8Var.getContext();
        cq8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
        final byte b = 0;
        final et4 et4Var = new et4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
        f27 f27Var = new f27((byte) 22);
        c8[] c8VarArr = new c8[5];
        f27Var.d = c8VarArr;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
        f27Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_arrow_back, fg6.M0(2131753741, null), false, null);
        c.setOnClickListener(new a80(swipeBack, (byte) 3));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View b6Var = new b6(context, (byte) 8);
        b6Var.setMinimumWidth(ul.M(196.0f));
        b6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
        if (fg6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = ul.M(8.0f);
        b6Var.setLayoutParams(layoutParams);
        x7 x7Var = new x7(context, null);
        f27Var.c = x7Var;
        x7Var.setMinimumWidth(ul.M(196.0f));
        x7Var.setDrawShadow(false);
        x7Var.setBackgroundColor(-14540254);
        x7Var.setTextColor(-1);
        x7Var.setOnValueChange(new ga2(et4Var, (byte) 6));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, n0f.o(-1, 44));
        View b6Var2 = new b6(context, (byte) 9);
        b6Var2.setMinimumWidth(ul.M(196.0f));
        b6Var2.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
        if (fg6.a0) {
            layoutParams2.gravity = 5;
        }
        layoutParams2.width = -1;
        layoutParams2.height = ul.M(8.0f);
        b6Var2.setLayoutParams(layoutParams2);
        final byte b2 = 3;
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_0_2, fg6.M0(2131744862, null), false, null);
        c2.d(-328966, -328966);
        c2.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                et4 et4Var2 = et4Var;
                switch (b3) {
                    case 0:
                        et4Var2.I(true, true, 0.2f);
                        break;
                    case 1:
                        et4Var2.I(true, true, 0.5f);
                        break;
                    case 2:
                        et4Var2.I(true, true, 1.0f);
                        break;
                    case 3:
                        et4Var2.I(true, true, 1.5f);
                        break;
                    default:
                        et4Var2.I(true, true, 2.0f);
                        break;
                }
            }
        });
        c2.setSelectorColor(268435455);
        c8VarArr[0] = c2;
        c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_slow, fg6.M0(2131744865, null), false, null);
        c3.d(-328966, -328966);
        final byte b3 = 1;
        c3.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                et4 et4Var2 = et4Var;
                switch (b32) {
                    case 0:
                        et4Var2.I(true, true, 0.2f);
                        break;
                    case 1:
                        et4Var2.I(true, true, 0.5f);
                        break;
                    case 2:
                        et4Var2.I(true, true, 1.0f);
                        break;
                    case 3:
                        et4Var2.I(true, true, 1.5f);
                        break;
                    default:
                        et4Var2.I(true, true, 2.0f);
                        break;
                }
            }
        });
        c3.setSelectorColor(268435455);
        c8VarArr[1] = c3;
        c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_normal, fg6.M0(2131744866, null), false, null);
        c4.d(-328966, -328966);
        final byte b4 = 2;
        c4.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                et4 et4Var2 = et4Var;
                switch (b32) {
                    case 0:
                        et4Var2.I(true, true, 0.2f);
                        break;
                    case 1:
                        et4Var2.I(true, true, 0.5f);
                        break;
                    case 2:
                        et4Var2.I(true, true, 1.0f);
                        break;
                    case 3:
                        et4Var2.I(true, true, 1.5f);
                        break;
                    default:
                        et4Var2.I(true, true, 2.0f);
                        break;
                }
            }
        });
        c4.setSelectorColor(268435455);
        c8VarArr[2] = c4;
        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_fast, fg6.M0(2131744869, null), false, null);
        c5.d(-328966, -328966);
        c5.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                et4 et4Var2 = et4Var;
                switch (b32) {
                    case 0:
                        et4Var2.I(true, true, 0.2f);
                        break;
                    case 1:
                        et4Var2.I(true, true, 0.5f);
                        break;
                    case 2:
                        et4Var2.I(true, true, 1.0f);
                        break;
                    case 3:
                        et4Var2.I(true, true, 1.5f);
                        break;
                    default:
                        et4Var2.I(true, true, 2.0f);
                        break;
                }
            }
        });
        c5.setSelectorColor(268435455);
        c8VarArr[3] = c5;
        c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, R.drawable.msg_speed_superfast, fg6.M0(2131744863, null), false, null);
        c6.d(-328966, -328966);
        final byte b5 = 4;
        c6.setOnClickListener(new View.OnClickListener() { // from class: zi2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                et4 et4Var2 = et4Var;
                switch (b32) {
                    case 0:
                        et4Var2.I(true, true, 0.2f);
                        break;
                    case 1:
                        et4Var2.I(true, true, 0.5f);
                        break;
                    case 2:
                        et4Var2.I(true, true, 1.0f);
                        break;
                    case 3:
                        et4Var2.I(true, true, 1.5f);
                        break;
                    default:
                        et4Var2.I(true, true, 2.0f);
                        break;
                }
            }
        });
        c6.setSelectorColor(268435455);
        c8VarArr[4] = c6;
        dd8Var.c3 = f27Var;
        f27Var.D0(true, dkb.B1);
        Context context2 = dd8Var.getContext();
        b83 b83Var = this.d;
        c8 c8Var = new c8(0, b83Var, context2, false, false);
        dd8Var.d3 = c8Var;
        c8Var.k(fg6.M0(2131744870, null), R.drawable.msg_speed, null);
        dd8Var.a1(true);
        dd8Var.d3.setMinimumWidth(ul.M(196.0f));
        dd8Var.d3.setRightIcon(R.drawable.msg_arrowright);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(dd8Var.d3);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) dd8Var.d3.getLayoutParams();
        if (fg6.a0) {
            layoutParams3.gravity = 5;
        }
        layoutParams3.width = -1;
        layoutParams3.height = ul.M(48.0f);
        dd8Var.d3.setLayoutParams(layoutParams3);
        int b6 = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) dd8Var.c3.b);
        c8 c8Var2 = dd8Var.d3;
        c8Var2.Q = new sc8(actionBarPopupWindow$ActionBarPopupWindowLayout, b6, (byte) 0);
        c8Var2.setOnClickListener(new tc8(this, (byte) 2));
        actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
        if (z) {
            l8 l8Var = new l8(svb.H8, b83Var, dd8Var.getContext());
            l8Var.setTag(R.id.fit_width_tag, 1);
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n0f.o(-1, 8));
        }
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        dd8 dd8Var = this.x;
        if (!dd8Var.d1 || storyItem == null || (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) || (M0 = qh7.s1(dd8Var.c2).M0(Long.valueOf(-dd8Var.b1))) == null) {
            return;
        }
        TLRPC.ChatFull N0 = qh7.s1(dd8Var.c2).N0(M0.id);
        if (N0 == null) {
            N0 = gk7.a0(dd8Var.c2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
        }
        if (N0 == null || !N0.can_view_stats) {
            return;
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_stats, fg6.M0(2131743136, null), false, this.d).setOnClickListener(new qg((Object) this, (Object) storyItem, (Object) this.e, (Object) M0, (byte) 14));
    }
}
