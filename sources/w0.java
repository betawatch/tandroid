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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, pa7 pa7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = pa7Var;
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
                ((glc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((ri2) view).c(z, true);
                break;
            case 3:
                ((kw1) obj).l8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                f32 f32Var = ((ChatAttachAlertPhotoLayout) obj).d;
                f32Var.g2.getActionBarMenuOnItemClick().b(i2);
                f32Var.h2.w(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                s54 s54Var = (s54) obj;
                if (s54Var.n != null && i2 != s54Var.s) {
                    sgc sgcVar = s54Var.r;
                    if (sgcVar != null) {
                        sgcVar.A = i2;
                    }
                    s54Var.b(i2, true);
                    s54Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((bc4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                fd4 fd4Var = (fd4) obj;
                dd4 dd4Var = fd4Var.L;
                if (dd4Var != null && i2 < dd4Var.l.size()) {
                    ((zc4) fd4Var.L.l.get(i2)).getClass();
                    ((zc4) fd4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((ud5) obj).h1.x(i2, true);
                break;
            case 10:
                ud5 ud5Var = (ud5) ((tg5) obj).d;
                ud5Var.z0(i2);
                ud5Var.dismiss();
                break;
            case 11:
                cp6 cp6Var = (cp6) obj;
                if (!cp6Var.c.q() && !cp6Var.c.I) {
                    int n0 = cp6Var.n0(i2);
                    if (cp6Var.c.getCurrentPosition() == n0) {
                        Object c0 = cp6Var.c0();
                        if (c0 instanceof bp6) {
                            ((bp6) c0).w();
                            break;
                        }
                    } else {
                        cp6Var.u0(n0, true);
                        cp6Var.c.E(n0);
                        break;
                    }
                }
                break;
            case 12:
                ((as6) obj).S.j1(i2 + 8);
                break;
            case 13:
                cjb cjbVar = (cjb) obj;
                boolean contains = cjbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = cjbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    cjbVar.e.remove(Integer.valueOf(i2));
                }
                bm.e0(cjbVar.b, new io7(cjbVar, r7));
                break;
            case 14:
                ((zs7) obj).y1(i2);
                break;
            case 15:
                q28 q28Var = (q28) obj;
                if (q28Var.e.getAdapter() instanceof u34) {
                    a54 a54Var = ((u34) q28Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !a54Var.x1) {
                        if (i2 == 0 && a54Var.w1) {
                            a54Var.P(true, true, false);
                            break;
                        }
                    } else {
                        a54Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                q28Var.e.x(i2, false);
                break;
            case 16:
                qf8 qf8Var = (qf8) obj;
                o8 o8Var = qf8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    qf8Var.L.d(true);
                }
                if (i2 == 0) {
                    dk.J(qf8Var.getParentActivity(), qf8Var.I.a(), new mf8(qf8Var, (byte) 4));
                    break;
                } else {
                    qf8Var.a0(qf8Var.b, qf8Var.c, true, 0);
                    qf8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                eh8 eh8Var = (eh8) obj;
                o8 o8Var2 = eh8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    eh8Var.n0.d(true);
                }
                if (i2 == 0) {
                    dk.J(eh8Var.getParentActivity(), eh8Var.V.a(), new xg8(eh8Var, b2));
                    break;
                } else {
                    eh8Var.j0(0, true);
                    break;
                }
                break;
            case 18:
                pa7 pa7Var = (pa7) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.f3(new sd7((Object) qfa.B(i2), pa7.B0(pa7Var.k), pa7Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((bw8) obj).b.x(i2, true);
                break;
            case 20:
                ysc yscVar = (ysc) obj;
                if (yscVar.V == null && view.getAlpha() != 0.0f) {
                    yscVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i2 == 0) {
                    by8 by8Var = profileActivity.O;
                    if (!by8Var.F1) {
                        if (kra.x0(by8Var.getClosestTab())) {
                            by8 by8Var2 = profileActivity.O;
                            profileActivity.O.Y0(by8Var2.x1(by8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            gkb D = gkb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new ay8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new ys8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (kra.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    by8 by8Var3 = profileActivity.O;
                    int x1 = by8Var3.x1(by8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    s71 s71Var = profileActivity.D5;
                    if (s71Var != null) {
                        s71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<pa7> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        sd7 sd7Var = new sd7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(R.raw.chats_archived, bm.V2(kh6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), kh6.M0(2131743473, null), sd7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    s71 s71Var2 = profileActivity.D5;
                    if (s71Var2 != null) {
                        s71Var2.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<pa7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                        profileActivity.D5 = new s71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        gg7 gg7Var = new gg7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? m41.b0(profileActivity).L(R.raw.contact_check, kh6.G(i, "StorySavedTitle", new Object[0]), kh6.M0(2131744071, null), kh6.M0(2131743473, null), gg7Var).j() : m41.b0(profileActivity).J(R.raw.chats_archived, kh6.G(i, "StoryArchived", new Object[0]), kh6.M0(2131743473, null), 5000, false, gg7Var).j()).w = new kk8(profileActivity, zArr3, (byte) 25);
                        break;
                    }
                }
                break;
            case 22:
                y79 y79Var = ((l79) obj).h;
                gb5 gb5Var = y79Var.d;
                ArrayList arrayList4 = y79Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    y79Var.w = true;
                    y79Var.h.a(i2, true);
                    int i7 = ((j79) arrayList4.get(i2)).d;
                    int K0 = gb5Var.K0();
                    if ((gb5Var.m(i7) != null || Math.abs(i7 - K0) <= y79Var.r * 9) && bna.c()) {
                        d79 d79Var = new d79(y79Var.getContext());
                        d79Var.a = ((j79) arrayList4.get(i2)).d;
                        gb5Var.v0(d79Var);
                        break;
                    } else {
                        y79Var.c.G0();
                        z17 z17Var = y79Var.f;
                        z17Var.b = K0 < i7 ? (byte) 0 : (byte) 1;
                        z17Var.n(i7, 0, false, false);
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
                ((so9) obj).Q.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                pza pzaVar = ((qza) obj).a2;
                int i9 = pza.w;
                pzaVar.a(i2);
                break;
            case 27:
                ((pza) obj).a(i2);
                break;
            default:
                hab habVar = (hab) obj;
                habVar.i0.E(i2);
                habVar.p0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
