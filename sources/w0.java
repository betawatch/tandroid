// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, ab7 ab7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = ab7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((xmc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((dj2) view).c(z, true);
                break;
            case 3:
                ((gw1) obj).i8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var = ((ChatAttachAlertPhotoLayout) obj).d;
                b32Var.g2.getActionBarMenuOnItemClick().b(i2);
                b32Var.h2.w(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                g64 g64Var = (g64) obj;
                if (g64Var.n != null && i2 != g64Var.s) {
                    gic gicVar = g64Var.r;
                    if (gicVar != null) {
                        gicVar.A = i2;
                    }
                    g64Var.b(i2, true);
                    g64Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((qc4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ud4 ud4Var = (ud4) obj;
                sd4 sd4Var = ud4Var.L;
                if (sd4Var != null && i2 < sd4Var.l.size()) {
                    ((od4) ud4Var.L.l.get(i2)).getClass();
                    ((od4) ud4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((re5) obj).h1.x(i2, true);
                break;
            case 10:
                re5 re5Var = (re5) ((qh5) obj).d;
                re5Var.z0(i2);
                re5Var.dismiss();
                break;
            case 11:
                yp6 yp6Var = (yp6) obj;
                if (!yp6Var.c.r() && !yp6Var.c.I) {
                    int o0 = yp6Var.o0(i2);
                    if (yp6Var.c.getCurrentPosition() == o0) {
                        Object d0 = yp6Var.d0();
                        if (d0 instanceof xp6) {
                            ((xp6) d0).w();
                            break;
                        }
                    } else {
                        yp6Var.v0(o0, true);
                        yp6Var.c.E(o0);
                        break;
                    }
                }
                break;
            case 12:
                ((ws6) obj).S.j1(i2 + 8);
                break;
            case 13:
                qkb qkbVar = (qkb) obj;
                boolean contains = qkbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = qkbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    qkbVar.e.remove(Integer.valueOf(i2));
                }
                bm.e0(qkbVar.b, new lb7(qkbVar, (byte) 3));
                break;
            case 14:
                ((mt7) obj).z1(i2);
                break;
            case 15:
                k38 k38Var = (k38) obj;
                if (k38Var.e.getAdapter() instanceof i44) {
                    o54 o54Var = ((i44) k38Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !o54Var.x1) {
                        if (i2 == 0 && o54Var.w1) {
                            o54Var.P(true, true, false);
                            break;
                        }
                    } else {
                        o54Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                k38Var.e.x(i2, false);
                break;
            case 16:
                mg8 mg8Var = (mg8) obj;
                o8 o8Var = mg8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    mg8Var.L.d(true);
                }
                if (i2 == 0) {
                    dk.J(mg8Var.getParentActivity(), mg8Var.I.a(), new ig8(mg8Var, (byte) 4));
                    break;
                } else {
                    mg8Var.b0(mg8Var.b, mg8Var.c, true, 0);
                    mg8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                zh8 zh8Var = (zh8) obj;
                o8 o8Var2 = zh8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    zh8Var.n0.d(true);
                }
                if (i2 == 0) {
                    dk.J(zh8Var.getParentActivity(), zh8Var.V.a(), new sh8(zh8Var, b2));
                    break;
                } else {
                    zh8Var.k0(0, true);
                    break;
                }
                break;
            case 18:
                ab7 ab7Var = (ab7) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new ge7((Object) qga.B(i2), ab7.B0(ab7Var.k), ab7Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((uw8) obj).b.x(i2, true);
                break;
            case 20:
                quc qucVar = (quc) obj;
                if (qucVar.V == null && view.getAlpha() != 0.0f) {
                    qucVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i2 == 0) {
                    wy8 wy8Var = profileActivity.O;
                    if (!wy8Var.F1) {
                        if (qsa.x0(wy8Var.getClosestTab())) {
                            wy8 wy8Var2 = profileActivity.O;
                            profileActivity.O.Y0(wy8Var2.x1(wy8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            ulb D = ulb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new vy8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new rt8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (qsa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    wy8 wy8Var3 = profileActivity.O;
                    int x1 = wy8Var3.x1(wy8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    v71 v71Var = profileActivity.D5;
                    if (v71Var != null) {
                        v71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<ab7> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.F(false);
                    if (!arrayList2.isEmpty()) {
                        ge7 ge7Var = new ge7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(R.raw.chats_archived, bm.V2(hi6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), hi6.M0(2131743443, null), ge7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    v71 v71Var2 = profileActivity.D5;
                    if (v71Var2 != null) {
                        v71Var2.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<ab7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i5).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.O.F(false);
                    if (z3) {
                        profileActivity.O.j1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new v71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        tg7 tg7Var = new tg7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? m41.b0(profileActivity).L(R.raw.contact_check, hi6.G(i, "StorySavedTitle", new Object[0]), hi6.M0(2131744041, null), hi6.M0(2131743443, null), tg7Var).j() : m41.b0(profileActivity).J(R.raw.chats_archived, hi6.G(i, "StoryArchived", new Object[0]), hi6.M0(2131743443, null), 5000, false, tg7Var).j()).w = new el8((Object) profileActivity, (Object) zArr3, (byte) 26);
                        break;
                    }
                }
                break;
            case 22:
                t89 t89Var = ((f89) obj).h;
                ac5 ac5Var = t89Var.d;
                ArrayList arrayList4 = t89Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    t89Var.w = true;
                    t89Var.h.a(i2, true);
                    int i7 = ((d89) arrayList4.get(i2)).d;
                    int K0 = ac5Var.K0();
                    if ((ac5Var.m(i7) != null || Math.abs(i7 - K0) <= t89Var.r * 9) && goa.c()) {
                        x79 x79Var = new x79(t89Var.getContext());
                        x79Var.a = ((d89) arrayList4.get(i2)).d;
                        ac5Var.v0(x79Var);
                        break;
                    } else {
                        t89Var.c.H0();
                        k27 k27Var = t89Var.f;
                        k27Var.b = K0 < i7 ? 0 : 1;
                        k27Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                rj rjVar = (rj) obj;
                EditTextBoldCursor editTextBoldCursor = rjVar.i1;
                bm.w1(editTextBoldCursor);
                rjVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                rjVar.dismiss();
                break;
            case 24:
                ((tp9) obj).Q.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                w0b w0bVar = ((x0b) obj).a2;
                int i9 = w0b.w;
                w0bVar.a(i2);
                break;
            case 27:
                ((w0b) obj).a(i2);
                break;
            default:
                sbb sbbVar = (sbb) obj;
                sbbVar.i0.E(i2);
                sbbVar.q0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
