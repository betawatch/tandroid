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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, xa7 xa7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = xa7Var;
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
                ((qmc) obj).a(Integer.valueOf(i2));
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
                b32Var.h2.v(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                e64 e64Var = (e64) obj;
                if (e64Var.n != null && i2 != e64Var.s) {
                    zhc zhcVar = e64Var.r;
                    if (zhcVar != null) {
                        zhcVar.A = i2;
                    }
                    e64Var.b(i2, true);
                    e64Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((oc4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                sd4 sd4Var = (sd4) obj;
                qd4 qd4Var = sd4Var.L;
                if (qd4Var != null && i2 < qd4Var.l.size()) {
                    ((md4) sd4Var.L.l.get(i2)).getClass();
                    ((md4) sd4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((pe5) obj).h1.x(i2, true);
                break;
            case 10:
                pe5 pe5Var = (pe5) ((oh5) obj).d;
                pe5Var.z0(i2);
                pe5Var.dismiss();
                break;
            case 11:
                wp6 wp6Var = (wp6) obj;
                if (!wp6Var.c.r() && !wp6Var.c.I) {
                    int o0 = wp6Var.o0(i2);
                    if (wp6Var.c.getCurrentPosition() == o0) {
                        Object d0 = wp6Var.d0();
                        if (d0 instanceof vp6) {
                            ((vp6) d0).v();
                            break;
                        }
                    } else {
                        wp6Var.v0(o0, true);
                        wp6Var.c.E(o0);
                        break;
                    }
                }
                break;
            case 12:
                ((us6) obj).S.j1(i2 + 8);
                break;
            case 13:
                jkb jkbVar = (jkb) obj;
                boolean contains = jkbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = jkbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    jkbVar.e.remove(Integer.valueOf(i2));
                }
                bm.e0(jkbVar.b, new lc7(jkbVar, b2));
                break;
            case 14:
                ((jt7) obj).z1(i2);
                break;
            case 15:
                g38 g38Var = (g38) obj;
                if (g38Var.e.getAdapter() instanceof g44) {
                    m54 m54Var = ((g44) g38Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !m54Var.x1) {
                        if (i2 == 0 && m54Var.w1) {
                            m54Var.P(true, true, false);
                            break;
                        }
                    } else {
                        m54Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                g38Var.e.x(i2, false);
                break;
            case 16:
                jg8 jg8Var = (jg8) obj;
                o8 o8Var = jg8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    jg8Var.L.d(true);
                }
                if (i2 == 0) {
                    dk.J(jg8Var.getParentActivity(), jg8Var.I.a(), new fg8(jg8Var, (byte) 4));
                    break;
                } else {
                    jg8Var.b0(jg8Var.b, jg8Var.c, true, 0);
                    jg8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                wh8 wh8Var = (wh8) obj;
                o8 o8Var2 = wh8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    wh8Var.n0.d(true);
                }
                if (i2 == 0) {
                    dk.J(wh8Var.getParentActivity(), wh8Var.V.a(), new ph8(wh8Var, b2));
                    break;
                } else {
                    wh8Var.k0(0, true);
                    break;
                }
                break;
            case 18:
                xa7 xa7Var = (xa7) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new de7((Object) nga.B(i2), xa7.B0(xa7Var.k), xa7Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((rw8) obj).b.x(i2, true);
                break;
            case 20:
                iuc iucVar = (iuc) obj;
                if (iucVar.V == null && view.getAlpha() != 0.0f) {
                    iucVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i2 == 0) {
                    sy8 sy8Var = profileActivity.O;
                    if (!sy8Var.F1) {
                        if (nsa.x0(sy8Var.getClosestTab())) {
                            sy8 sy8Var2 = profileActivity.O;
                            profileActivity.O.Y0(sy8Var2.x1(sy8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            nlb D = nlb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new ry8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new ot8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (nsa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    sy8 sy8Var3 = profileActivity.O;
                    int x1 = sy8Var3.x1(sy8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    v71 v71Var = profileActivity.D5;
                    if (v71Var != null) {
                        v71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<xa7> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        de7 de7Var = new de7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(R.raw.chats_archived, bm.V2(fi6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), fi6.M0(2131743443, null), de7Var).j();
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
                    SparseArray<xa7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                        qg7 qg7Var = new qg7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? m41.b0(profileActivity).L(R.raw.contact_check, fi6.G(i, "StorySavedTitle", new Object[0]), fi6.M0(2131744041, null), fi6.M0(2131743443, null), qg7Var).j() : m41.b0(profileActivity).J(R.raw.chats_archived, fi6.G(i, "StoryArchived", new Object[0]), fi6.M0(2131743443, null), 5000, false, qg7Var).j()).w = new bl8(profileActivity, zArr3, (byte) 25);
                        break;
                    }
                }
                break;
            case 22:
                q89 q89Var = ((c89) obj).h;
                yb5 yb5Var = q89Var.d;
                ArrayList arrayList4 = q89Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    q89Var.w = true;
                    q89Var.h.a(i2, true);
                    int i7 = ((a89) arrayList4.get(i2)).d;
                    int K0 = yb5Var.K0();
                    if ((yb5Var.m(i7) != null || Math.abs(i7 - K0) <= q89Var.r * 9) && doa.c()) {
                        u79 u79Var = new u79(q89Var.getContext());
                        u79Var.a = ((a89) arrayList4.get(i2)).d;
                        yb5Var.v0(u79Var);
                        break;
                    } else {
                        q89Var.c.H0();
                        h27 h27Var = q89Var.f;
                        h27Var.b = K0 < i7 ? 0 : 1;
                        h27Var.d(i7, 0, false, false);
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
                ((pp9) obj).Q.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                t0b t0bVar = ((u0b) obj).a2;
                int i9 = t0b.w;
                t0bVar.a(i2);
                break;
            case 27:
                ((t0b) obj).a(i2);
                break;
            default:
                pbb pbbVar = (pbb) obj;
                pbbVar.i0.E(i2);
                pbbVar.q0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
