// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.SaveToGallerySettingsActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class va3 extends ma {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ va3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.d) {
            case 0:
                sa3 sa3Var = (sa3) ((xa3) this.e).n3.get(kg9Var.b());
                int i = sa3Var.a;
                if (i != 5) {
                    if (i != 2 || sa3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = kg9Var.f;
                if (i2 == 2 || i2 == 0) {
                    break;
                }
            case 2:
                int i3 = kg9Var.f;
                if (i3 != 1 && i3 != 2 && i3 != 4) {
                    break;
                }
                break;
            case 3:
                int i4 = kg9Var.f;
                if (i4 != 4 && i4 != 3 && i4 != 5) {
                    break;
                }
                break;
            case 4:
                break;
            default:
                int i5 = kg9Var.f;
                if (i5 != 1 && i5 != 2 && i5 != 4 && i5 != 6) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // of9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((xa3) obj).n3.size();
            case 1:
                return ((nt) obj).h.size();
            case 2:
                return ((v71) obj).c.size();
            case 3:
                return ((kf6) obj).s.size();
            case 4:
                return ((vc9) obj).d.size();
            default:
                return ((SaveToGallerySettingsActivity) obj).s.size();
        }
    }

    @Override // of9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sa3) ((xa3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((nt) obj).h;
                if (i < 0 || i >= arrayList.size()) {
                    return 0;
                }
                return ((mt) arrayList.get(i)).a;
            case 2:
                return ((u71) ((v71) obj).c.get(i)).a;
            case 3:
                ArrayList arrayList2 = ((kf6) obj).s;
                if (i < 0 || i >= arrayList2.size()) {
                    return 2;
                }
                return ((ef6) arrayList2.get(i)).a;
            case 4:
                return ((mc9) ((vc9) obj).d.get(i)).a;
            default:
                return ((k1a) ((SaveToGallerySettingsActivity) obj).s.get(i)).a;
        }
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        float f;
        CharSequence charSequence;
        Boolean bool = null;
        String str = null;
        bool = null;
        int i2 = 0;
        i2 = 0;
        switch (this.d) {
            case 0:
                xa3 xa3Var = (xa3) this.e;
                ArrayList arrayList = xa3Var.n3;
                int b = kg9Var.b();
                View view = kg9Var.a;
                sa3 sa3Var = (sa3) arrayList.get(b);
                int i3 = kg9Var.f;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 != 5) {
                                        if (i3 == 6) {
                                            ((ya3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((tfe) view).k(sa3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((zl5) view).setText(sa3Var.f);
                                    break;
                                }
                            } else {
                                ((jge) view).setText(sa3Var.f);
                                break;
                            }
                        } else {
                            qa3 qa3Var = (qa3) view;
                            int i4 = sa3Var.d;
                            int i5 = sa3Var.e;
                            int i6 = sa3Var.c;
                            CharSequence charSequence2 = sa3Var.f;
                            String str2 = sa3Var.g;
                            int i7 = i + 1;
                            boolean z2 = i7 < b() && ((sa3) arrayList.get(i7)).a == i3;
                            ImageView imageView = qa3Var.a;
                            if (i6 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = aje.I.o();
                                rb7 rb7Var = new rb7((byte) 1);
                                rb7Var.b(i4, i5);
                                rb7Var.b = o;
                                imageView.setBackground(rb7Var);
                                imageView.setImageResource(i6);
                            }
                            qa3Var.b.setText(charSequence2);
                            qa3Var.d.setText(str2);
                            qa3Var.e = z2;
                            qa3Var.setWillNotDraw(!z2);
                            int i8 = sa3Var.h;
                            if (i8 >= 0) {
                                wa3[] wa3VarArr = xa3Var.r3;
                                if (i8 >= wa3VarArr.length || wa3VarArr[i8].c > 0) {
                                    bool = Boolean.valueOf(xa3Var.t3[i8]);
                                }
                            }
                            ImageView imageView2 = qa3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(h63.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((za3) view).a.setText(sa3Var.f);
                        break;
                    }
                } else {
                    s71 s71Var = (s71) view;
                    if (xa3Var.r3 != null) {
                        s71Var.e(xa3Var.u3, xa3Var.i3, xa3Var.s3);
                    }
                    xa3Var.i3 = false;
                    break;
                }
                break;
            case 1:
                if (i >= 0 && i < ((nt) this.e).h.size()) {
                    mt mtVar = (mt) ((nt) this.e).h.get(i);
                    int i9 = i + 1;
                    boolean z3 = i9 < ((nt) this.e).h.size() && ((mt) ((nt) this.e).h.get(i9)).a == mtVar.a;
                    int i10 = kg9Var.f;
                    if (i10 != 0) {
                        if (i10 != 2) {
                            if (i10 == 1) {
                                xfe xfeVar = (xfe) kg9Var.a;
                                byte b2 = mtVar.d;
                                if (b2 == 1) {
                                    z = ((nt) this.e).d.keep_archived_unmuted;
                                    xfeVar.setCheckBoxIcon(0);
                                } else if (b2 == 4) {
                                    z = ((nt) this.e).d.keep_archived_folders;
                                    xfeVar.setCheckBoxIcon(0);
                                } else if (b2 == 7) {
                                    nt ntVar = (nt) this.e;
                                    boolean z4 = ntVar.d.archive_and_mute_new_noncontact_peers;
                                    if (!ntVar.getUserConfig().p() && !((nt) this.e).getMessagesController().r4.b1.f) {
                                        i2 = R.drawable.permission_locked;
                                    }
                                    xfeVar.setCheckBoxIcon(i2);
                                    z = z4;
                                }
                                xfeVar.f(mtVar.c, z, z3);
                                break;
                            }
                        } else {
                            jge jgeVar = (jge) kg9Var.a;
                            if (!TextUtils.isEmpty(mtVar.c)) {
                                jgeVar.setFixedSize(0);
                                jgeVar.setText(mtVar.c);
                                break;
                            } else {
                                jgeVar.setFixedSize(12);
                                jgeVar.setText(null);
                                break;
                            }
                        }
                    } else {
                        ((zl5) kg9Var.a).setText(mtVar.c);
                        break;
                    }
                }
                break;
            case 2:
                v71 v71Var = (v71) this.e;
                ArrayList arrayList2 = v71Var.c;
                if (((u71) arrayList2.get(i)).a == 2) {
                    y5f y5fVar = (y5f) kg9Var.a;
                    n71 n71Var = ((u71) arrayList2.get(i)).c;
                    TLObject f2 = v71Var.getMessagesController().f2(n71Var.a);
                    if (f2 instanceof qzc) {
                        qzc qzcVar = (qzc) f2;
                        str = qzcVar.self ? ki6.M0(2131745463, null) : hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                    } else if (f2 instanceof tub) {
                        str = ((tub) f2).title;
                    }
                    y5fVar.setSelfAsSavedMessages(true);
                    y5fVar.e(f2, str, p71.f(n71Var.b), i == arrayList2.size() - 1 || ((u71) arrayList2.get(i + 1)).a == 2);
                    break;
                }
                break;
            case 3:
                ArrayList arrayList3 = ((kf6) this.e).s;
                if (i >= 0 && i < arrayList3.size()) {
                    ef6 ef6Var = (ef6) arrayList3.get(i);
                    int i11 = kg9Var.f;
                    View view2 = kg9Var.a;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3 && i11 != 4) {
                                    if (i11 == 5) {
                                        tfe tfeVar = (tfe) view2;
                                        if (ef6Var.f) {
                                            tfeVar.l(ef6Var.c, gj7.g1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i12 = i + 1;
                                    boolean z5 = i12 < arrayList3.size() && ((ef6) arrayList3.get(i12)).a != 2;
                                    jf6 jf6Var = (jf6) view2;
                                    Switch r2 = jf6Var.f;
                                    ImageView imageView3 = jf6Var.e;
                                    vo voVar = jf6Var.d;
                                    ImageView imageView4 = jf6Var.a;
                                    yb ybVar = jf6Var.c;
                                    int i13 = ef6Var.a;
                                    String str3 = ef6Var.c;
                                    int i14 = ef6Var.e;
                                    ji2 ji2Var = jf6Var.h;
                                    if (i13 == 3) {
                                        ji2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ef6Var.d);
                                        ybVar.setText(str3);
                                        boolean z6 = Integer.bitCount(i14) > 1;
                                        jf6Var.w = z6;
                                        if (z6) {
                                            jf6Var.c(ef6Var, false);
                                            voVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            voVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        ybVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(crh.e(i14), false);
                                        jf6Var.r = Integer.bitCount(i14) > 1;
                                    } else {
                                        ji2Var.setVisibility(0);
                                        ji2Var.a(crh.e(i14), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        voVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        ybVar.setText(str3);
                                        ybVar.setTranslationX(nm.M(41.0f) * (ki6.a0 ? -2.2f : 1.0f));
                                        jf6Var.w = false;
                                        jf6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jf6Var.b.getLayoutParams();
                                    if (ef6Var.a == 3) {
                                        f = (ki6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = nm.M(f);
                                    jf6Var.n = z5;
                                    jf6Var.setWillNotDraw((z5 || jf6Var.r) ? false : true);
                                    jf6Var.b(crh.f(), false);
                                    break;
                                }
                            } else {
                                jge jgeVar2 = (jge) view2;
                                String str4 = ef6Var.c;
                                if (TextUtils.isEmpty(str4)) {
                                    jgeVar2.setFixedSize(12);
                                } else {
                                    jgeVar2.setFixedSize(0);
                                }
                                jgeVar2.setText(str4);
                                jgeVar2.setContentDescription(str4);
                                jgeVar2.setBackground(null);
                                break;
                            }
                        } else {
                            ((if6) view2).a();
                            break;
                        }
                    } else {
                        ((zl5) view2).setText(ef6Var.c);
                        break;
                    }
                }
                break;
            case 4:
                int i15 = kg9Var.f;
                if (i15 == 0 || i15 == 3) {
                    tc9 tc9Var = (tc9) kg9Var.a;
                    tc9Var.setScaleX(1.0f);
                    tc9Var.setScaleY(1.0f);
                    tc9Var.d(i, ((mc9) ((vc9) this.e).d.get(i)).c);
                    break;
                }
            default:
                View view3 = kg9Var.a;
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.e;
                ArrayList arrayList4 = saveToGallerySettingsActivity.s;
                if (((k1a) arrayList4.get(i)).a != 1) {
                    if (((k1a) arrayList4.get(i)).a != 6) {
                        if (((k1a) arrayList4.get(i)).a != 7) {
                            if (((k1a) arrayList4.get(i)).a != 5) {
                                if (((k1a) arrayList4.get(i)).a == 2) {
                                    y5f y5fVar2 = (y5f) view3;
                                    m1a m1aVar = ((k1a) arrayList4.get(i)).c;
                                    Object f22 = saveToGallerySettingsActivity.getMessagesController().f2(m1aVar.d);
                                    if (f22 instanceof qzc) {
                                        qzc qzcVar2 = (qzc) f22;
                                        charSequence = qzcVar2.self ? ki6.M0(2131745463, null) : hx2.m(0, qzcVar2.first_name, qzcVar2.last_name);
                                    } else {
                                        charSequence = f22 instanceof tub ? ((tub) f22).title : null;
                                    }
                                    y5fVar2.setSelfAsSavedMessages(true);
                                    StringBuilder sb = new StringBuilder();
                                    if (m1aVar.a()) {
                                        if (m1aVar.a) {
                                            sb.append(ki6.M0(2131745482, null));
                                        }
                                        if (m1aVar.b) {
                                            if (sb.length() != 0) {
                                                sb.append(", ");
                                            }
                                            long j = m1aVar.c;
                                            if (j <= 0 || j >= 4194304000L) {
                                                sb.append(ki6.a0("SaveToGalleryVideos", null, 2131745475, new Object[0]));
                                            } else {
                                                sb.append(ki6.a0("SaveToGalleryVideosUpTo", null, 2131745474, nm.j0(j, true, false)));
                                            }
                                        }
                                    } else {
                                        sb.append(ki6.M0(2131745483, null));
                                    }
                                    y5fVar2.e(f22, charSequence, sb, i == arrayList4.size() - 1 || ((k1a) arrayList4.get(i + 1)).a == 2);
                                    break;
                                }
                            } else {
                                ((zl5) view3).setText(((k1a) arrayList4.get(i)).d);
                                break;
                            }
                        } else {
                            jge jgeVar3 = (jge) view3;
                            if (i != saveToGallerySettingsActivity.h) {
                                jgeVar3.setText(((k1a) arrayList4.get(i)).d);
                                break;
                            } else {
                                long j2 = saveToGallerySettingsActivity.k0().c;
                                if (saveToGallerySettingsActivity.c == null) {
                                    int i16 = saveToGallerySettingsActivity.a;
                                    if (i16 != 1) {
                                        if (i16 != 4) {
                                            if (i16 == 2) {
                                                jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintGroup", null, 2131745477, new Object[0]));
                                                break;
                                            }
                                        } else {
                                            jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintChannels", null, 2131745479, new Object[0]));
                                            break;
                                        }
                                    } else {
                                        jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintUser", null, 2131745476, new Object[0]));
                                        break;
                                    }
                                } else {
                                    jgeVar3.setText(ki6.a0("SaveToGalleryVideoHintCurrent", null, 2131745478, new Object[0]));
                                    break;
                                }
                            }
                        }
                    } else {
                        xfe xfeVar2 = (xfe) view3;
                        n1a k0 = saveToGallerySettingsActivity.k0();
                        if (i != saveToGallerySettingsActivity.e) {
                            xfeVar2.f(ki6.M0(2131745475, null), k0.b, false);
                            int i17 = aje.Rj;
                            xfeVar2.c(saveToGallerySettingsActivity.getThemedColor(i17), R.drawable.msg_filled_data_videos);
                            saveToGallerySettingsActivity.j0(xfeVar2, i17);
                            break;
                        } else {
                            xfeVar2.f(ki6.M0(2131745482, null), k0.a, true);
                            int i18 = aje.Uj;
                            xfeVar2.c(saveToGallerySettingsActivity.getThemedColor(i18), R.drawable.msg_filled_data_photos);
                            saveToGallerySettingsActivity.j0(xfeVar2, i18);
                            break;
                        }
                    }
                } else {
                    ((tfe) view3).setNeedDivider(saveToGallerySettingsActivity.w.size() > 0);
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        int i2;
        View view3;
        View view4;
        View view5;
        int i3;
        int i4;
        TLObject O0;
        int i5;
        View view6;
        byte b = this.d;
        View view7 = null;
        Object obj = this.e;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                xa3 xa3Var = (xa3) obj;
                wie wieVar = xa3Var.r2;
                if (i == 0) {
                    Context context = xa3Var.getContext();
                    int[] iArr = ab3.s;
                    ua3 ua3Var = new ua3(this, context, iArr.length, iArr, ab3.w);
                    xa3Var.y3 = ua3Var;
                    ua3Var.setInterceptTouch(false);
                    View view8 = xa3Var.y3;
                    view8.setTag(-33024);
                    view = view8;
                } else if (i == 1) {
                    Context context2 = xa3Var.getContext();
                    za3 za3Var = new za3(context2);
                    TextView textView = new TextView(context2);
                    za3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    cke.X(textView, aje.s6, null);
                    za3Var.addView(textView, nqh.d(-1, -2.0f, yv7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    za3Var.setTag(-33024);
                    view = za3Var;
                } else if (i == 3) {
                    view = new jge(xa3Var.getContext());
                } else if (i == 4) {
                    View zl5Var = new zl5(xa3Var.getContext());
                    cke.h(aje.X5, wieVar, zl5Var);
                    view = zl5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        ya3 ya3Var = new ya3(xa3Var.getContext());
                        ya3Var.a = new Path();
                        Paint paint = new Paint(1);
                        ya3Var.b = paint;
                        ya3Var.c = true;
                        paint.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(-0.66f), 251658240);
                        paint.setColor(aje.v0(null, aje.X5, false));
                        view = ya3Var;
                    } else if (i != 7) {
                        view = new qa3(xa3Var.z3, xa3Var.getContext());
                    } else {
                        View g82Var = new g82(xa3Var.getContext(), b4);
                        int i6 = aje.X5;
                        int i7 = xa3.A3;
                        cke.h(i6, xa3Var.r2, g82Var);
                        view = g82Var;
                    }
                } else {
                    tfe tfeVar = new tfe(xa3Var.getContext());
                    cke.W(tfeVar.getTextView(), aje.j7, wieVar);
                    cke.h(aje.X5, wieVar, tfeVar);
                    view = tfeVar;
                }
                return new ue9(view);
            case 1:
                nt ntVar = (nt) obj;
                return new ue9(i == 0 ? new zl5(ntVar.getParentActivity()) : i == 1 ? new xfe(ntVar.getParentActivity()) : new jge(ntVar.getParentActivity()));
            case 2:
                if (i == 1) {
                    tfe tfeVar2 = new tfe(viewGroup.getContext());
                    tfeVar2.o(R.drawable.msg_contact_add, ki6.M0(2131747488, null), true);
                    tfeVar2.g(aje.p6, aje.o6);
                    cke.h(aje.X5, null, tfeVar2);
                    view3 = tfeVar2;
                } else {
                    if (i == 2) {
                        View y5fVar = new y5f(4, 0, null, viewGroup.getContext(), false, false);
                        cke.h(aje.X5, null, y5fVar);
                        view2 = y5fVar;
                        i2 = -2;
                        return ss6.i(view2, view2, -1, i2);
                    }
                    if (i == 3) {
                        view3 = new yka(viewGroup.getContext(), (g59) null);
                    } else {
                        if (i != 4) {
                            i2 = -2;
                            view2 = null;
                            return ss6.i(view2, view2, -1, i2);
                        }
                        tfe tfeVar3 = new tfe(viewGroup.getContext());
                        tfeVar3.k(ki6.M0(2131747480, null), false);
                        tfeVar3.g(-1, aje.j7);
                        cke.h(aje.X5, null, tfeVar3);
                        view3 = tfeVar3;
                    }
                }
                view2 = view3;
                i2 = -2;
                return ss6.i(view2, view2, -1, i2);
            case 3:
                kf6 kf6Var = (kf6) obj;
                Context context3 = viewGroup.getContext();
                return new ue9(i == 0 ? new zl5(context3) : i == 1 ? new if6(kf6Var, context3) : i == 2 ? new df6(context3) : (i == 3 || i == 4) ? new jf6(kf6Var, context3) : i == 5 ? new tfe(23, null, context3, false, true) : null);
            case 4:
                vc9 vc9Var = (vc9) obj;
                if (i == 1) {
                    vc9Var.V = new FrameLayout(vc9Var.getContext());
                    qt8 qt8Var = new qt8(0, null, vc9Var.getContext());
                    vc9Var.y0 = qt8Var;
                    int v0 = aje.v0(null, aje.z8, false);
                    int i8 = aje.b5;
                    qt8Var.setColor(ro2.f(0.7f, v0, aje.v0(null, i8, false)));
                    cke.s(vc9Var.y0, i8, null, PorterDuff.Mode.MULTIPLY);
                    vc9Var.y0.setScaleX(0.0f);
                    vc9Var.y0.setScaleY(0.0f);
                    vc9Var.y0.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
                    vc9Var.V.addView(vc9Var.y0, nqh.e(26, 26, 17));
                    vc9Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: lc9
                        public final /* synthetic */ va3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b5 = b2;
                            va3 va3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    vc9 vc9Var2 = (vc9) va3Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new lt8(vc9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((vc9) va3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view4 = vc9Var.V;
                } else if (i != 2) {
                    view4 = new tc9(vc9Var, vc9Var.getContext());
                } else {
                    vc9Var.W = new u6a(vc9Var, vc9Var.getContext());
                    f73 f73Var = new f73(vc9Var, vc9Var.getContext());
                    vc9Var.z0 = f73Var;
                    f73Var.setImageResource(R.drawable.msg_reactions_expand);
                    vc9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = vc9Var.Q0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        vc9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        cke.s(vc9Var.z0, aje.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    f73 f73Var2 = vc9Var.z0;
                    int M = nm.M(28.0f);
                    int i9 = aje.c6;
                    cke.R(f73Var2, aje.g0(M, 0, ro2.p(aje.v0(null, i9, false), 40)), null, cke.g(i9, 40), null);
                    vc9Var.z0.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
                    vc9Var.z0.setContentDescription(ki6.M0(2131754879, null));
                    vc9Var.W.addView(vc9Var.z0, nqh.e(30, 30, 17));
                    vc9Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: lc9
                        public final /* synthetic */ va3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view9) {
                            byte b52 = b3;
                            va3 va3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view9.getLocationOnScreen(new int[2]);
                                    vc9 vc9Var2 = (vc9) va3Var.e;
                                    view9.getMeasuredWidth();
                                    view9.getMeasuredHeight();
                                    new lt8(vc9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((vc9) va3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view4 = vc9Var.W;
                }
                int topOffset = ((vc9Var.getLayoutParams().height - ((int) vc9Var.getTopOffset())) - vc9Var.getPaddingTop()) - vc9Var.getPaddingBottom();
                view4.setLayoutParams(new wf9(topOffset - nm.M(12.0f), topOffset));
                return new ue9(view4);
            default:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                switch (i) {
                    case 1:
                        tfe tfeVar4 = new tfe(viewGroup.getContext());
                        tfeVar4.o(R.drawable.msg_contact_add, ki6.M0(2131747488, null), true);
                        tfeVar4.g(aje.p6, aje.o6);
                        cke.h(aje.X5, null, tfeVar4);
                        view5 = tfeVar4;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 2:
                        y5f y5fVar2 = new y5f(4, 0, null, viewGroup.getContext(), false, false);
                        cke.h(aje.X5, null, y5fVar2);
                        view7 = y5fVar2;
                        i3 = -2;
                        break;
                    case 3:
                        view5 = new yka(viewGroup.getContext(), (g59) null);
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 4:
                        tfe tfeVar5 = new tfe(viewGroup.getContext());
                        tfeVar5.k(ki6.M0(2131747480, null), false);
                        tfeVar5.g(-1, aje.j7);
                        cke.h(aje.X5, null, tfeVar5);
                        view5 = tfeVar5;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 5:
                        zl5 zl5Var2 = new zl5(viewGroup.getContext());
                        cke.h(aje.X5, null, zl5Var2);
                        view5 = zl5Var2;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 6:
                        xfe xfeVar = new xfe(viewGroup.getContext());
                        cke.h(aje.X5, null, xfeVar);
                        view5 = xfeVar;
                        view7 = view5;
                        i3 = -2;
                        break;
                    case 7:
                        view7 = new jge(viewGroup.getContext());
                        i3 = -2;
                        break;
                    case 8:
                        LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                        linearLayout.setOrientation(1);
                        a7a a7aVar = new a7a(saveToGallerySettingsActivity.getParentActivity());
                        FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                        l1a l1aVar = new l1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        l1aVar.setTextSize(nm.M(13.0f));
                        l1aVar.setText(nm.j0(524288L, true, false));
                        frameLayout.addView(l1aVar, nqh.e(-2, -2, 83));
                        l1a l1aVar2 = new l1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        l1aVar2.setTextSize(nm.M(13.0f));
                        frameLayout.addView(l1aVar2, nqh.e(-2, -2, 81));
                        l1a l1aVar3 = new l1a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        l1aVar3.setTextSize(nm.M(13.0f));
                        l1aVar3.setText(nm.j0(4194304000L, true, false));
                        frameLayout.addView(l1aVar3, nqh.e(-2, -2, 85));
                        long j = 4194304000L;
                        linearLayout.addView(frameLayout, nqh.t(-1, 20, 0, 21, 10, 21, 0));
                        linearLayout.addView(a7aVar, nqh.t(-1, 38, 0, 5, 0, 5, 4));
                        long j2 = saveToGallerySettingsActivity.k0().c;
                        if (j2 >= 0 && j2 <= 4194304000L) {
                            j = j2;
                        }
                        a7aVar.setReportChanges(true);
                        long j3 = j;
                        a7aVar.setDelegate(new un2((byte) 16, this, a7aVar, l1aVar, l1aVar2, l1aVar3, false));
                        a7aVar.setProgress(((float) j3) > 7.340032E7f ? h50.B(j3 - 104857600, 4.0894464E9f, 0.3f, 0.7f) : ((j3 - 524288) / 1.0433331E8f) * 0.7f);
                        a7aVar.y.o(false, a7aVar.getProgress());
                        cke.h(aje.X5, null, linearLayout);
                        view7 = linearLayout;
                        i3 = -2;
                        break;
                    case 9:
                        x5f x5fVar = new x5f(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                        if (fj3.D(saveToGallerySettingsActivity.b)) {
                            i5 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = gj7.w1(i5).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                        } else {
                            i4 = ((e) saveToGallerySettingsActivity).currentAccount;
                            O0 = gj7.w1(i4).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                        }
                        x5fVar.a(null, O0);
                        cke.h(aje.X5, saveToGallerySettingsActivity.getResourceProvider(), x5fVar);
                        view6 = x5fVar;
                        view7 = view6;
                        i3 = -2;
                        break;
                    case 10:
                        view6 = new yka(viewGroup.getContext(), (g59) null);
                        view7 = view6;
                        i3 = -2;
                        break;
                    default:
                        i3 = -2;
                        break;
                }
                return ss6.i(view7, view7, -1, i3);
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        int b;
        switch (this.d) {
            case 4:
                ArrayList arrayList = ((vc9) this.e).d;
                int i = kg9Var.f;
                if ((i == 0 || i == 3) && (b = kg9Var.b()) >= 0 && b < arrayList.size()) {
                    ((tc9) kg9Var.a).f(((mc9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
